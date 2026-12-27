/* Copyright 2026 yuroyami. Apache License, Version 2.0 (see LICENSE). */

@file:OptIn(ObsoleteWorkersApi::class, ExperimentalAtomicApi::class)

package io.github.yuroyami.kiterender.surface

import platform.Foundation.NSCondition
import platform.Foundation.NSThread
import platform.QuartzCore.CATransaction
import platform.darwin.dispatch_async
import platform.darwin.dispatch_get_main_queue
import kotlin.concurrent.atomics.AtomicBoolean
import kotlin.concurrent.atomics.ExperimentalAtomicApi
import kotlin.native.concurrent.ObsoleteWorkersApi
import kotlin.native.concurrent.TransferMode
import kotlin.native.concurrent.Worker

/** A [RenderThread] on a Kotlin/Native worker. A task that throws prints its error, and the worker goes on. */
internal class WorkerRenderThread(name: String) : RenderThread {

    private val worker = Worker.start(name = name)
    private val hasQuit = AtomicBoolean(false)

    private class MainCall(val task: () -> Unit) {
        var done = false
        var failure: Throwable? = null
    }

    // Guards [mainCall] and the results of the calls between the two threads.
    private val lock = NSCondition()

    // The task of [runOnMain] that no one has started yet.
    private var mainCall: MainCall? = null

    override fun post(delayMs: Long, task: () -> Unit) {
        if (hasQuit.load()) return
        try {
            worker.executeAfter(delayMs * 1_000) {
                try {
                    task()
                } catch (error: Throwable) {
                    println("KiteRender: a task on the GL render thread failed")
                    error.printStackTrace()
                }
            }
        } catch (_: IllegalStateException) {
            // The worker ended between the check and the call, so there is nothing left to draw.
        }
    }

    override fun runAndWait(task: () -> Unit) {
        if (Worker.current == worker) return task()
        if (hasQuit.load()) return
        val call = MainCall(task)
        val _ = worker.execute(TransferMode.SAFE, { { finish(call) } }) { job -> job() }
        // The task can need the main thread, which waits here. So this wait runs what [runOnMain] asks for.
        val isMain = NSThread.isMainThread
        while (true) {
            val asked = locked {
                while (!call.done && (!isMain || mainCall == null)) lock.wait()
                if (call.done) null else mainCall
            } ?: break
            serve(asked)
        }
        call.failure?.let { throw it }
    }

    /**
     * Runs [task] on the main thread and waits until it returns. Throws what [task] throws.
     * Call it on this render thread only. It works also while the main thread waits in [runAndWait].
     */
    fun runOnMain(task: () -> Unit) {
        val call = MainCall(task)
        locked {
            mainCall = call
            lock.broadcast()
        }
        dispatch_async(dispatch_get_main_queue()) { serve(call) }
        locked { while (!call.done) lock.wait() }
        call.failure?.let { throw it }
    }

    // On the main thread. The main queue and [runAndWait] can both come here for one call, and the first one runs it.
    private fun serve(call: MainCall) {
        if (locked { mainCall !== call }) return
        // A pending layout can remove the view, which waits for this thread. It must run before the call starts.
        CATransaction.flush()
        val mine = locked { (mainCall === call).also { if (it) mainCall = null } }
        if (mine) finish(call)
    }

    private fun finish(call: MainCall) {
        val failure = runCatching(call.task).exceptionOrNull()
        locked {
            call.failure = failure
            call.done = true
            lock.broadcast()
        }
    }

    private inline fun <T> locked(block: () -> T): T {
        lock.lock()
        try {
            return block()
        } finally {
            lock.unlock()
        }
    }

    override fun quit() {
        if (!hasQuit.compareAndSet(expectedValue = false, newValue = true)) return
        val _ = worker.requestTermination(processScheduledJobs = true)
    }
}
