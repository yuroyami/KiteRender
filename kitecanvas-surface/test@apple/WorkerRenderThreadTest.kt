/* Copyright 2026 yuroyami. Apache License, Version 2.0 (see LICENSE). */

@file:OptIn(ExperimentalAtomicApi::class)

package io.github.yuroyami.kitecanvas.surface

import platform.Foundation.NSDate
import platform.Foundation.NSRunLoop
import platform.Foundation.NSThread
import platform.Foundation.dateWithTimeIntervalSinceNow
import platform.Foundation.runUntilDate
import kotlin.concurrent.atomics.AtomicInt
import kotlin.concurrent.atomics.ExperimentalAtomicApi
import kotlin.concurrent.atomics.plusAssign
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

/** The calls between the render thread and the main thread. The tests run on the main thread. */
class WorkerRenderThreadTest {

    private val thread = WorkerRenderThread("WorkerRenderThreadTest")
    private val onMain = AtomicInt(0)

    @AfterTest
    fun quit() = thread.quit()

    private fun countOnMain() {
        if (NSThread.isMainThread) onMain += 1
    }

    private fun awaitCount(count: Int) {
        repeat(500) {
            if (onMain.load() == count) return
            NSRunLoop.mainRunLoop.runUntilDate(NSDate.dateWithTimeIntervalSinceNow(0.01))
        }
        assertEquals(count, onMain.load())
    }

    @Test
    fun theMainThreadRunsATaskWhileItWaits() {
        repeat(100) {
            thread.post { thread.runOnMain(::countOnMain) }
            thread.runAndWait { thread.runOnMain(::countOnMain) }
            assertEquals(2 * it + 2, onMain.load())
        }
        // The main queue still holds a block of each call, which must do nothing.
        NSRunLoop.mainRunLoop.runUntilDate(NSDate.dateWithTimeIntervalSinceNow(0.05))
        assertEquals(200, onMain.load())
    }

    @Test
    fun theMainQueueRunsATask() {
        thread.post { thread.runOnMain(::countOnMain) }
        awaitCount(1)
    }

    @Test
    fun aFailureOnTheMainThreadComesBack() {
        val error = assertFailsWith<IllegalStateException> { thread.runAndWait { thread.runOnMain { error("no storage") } } }
        assertEquals("no storage", error.message)
        var ran = false
        thread.runAndWait { ran = true }
        assertTrue(ran, "the thread stopped after a failure")
    }
}
