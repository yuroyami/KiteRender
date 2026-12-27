/* Copyright 2026 yuroyami. Apache License, Version 2.0 (see LICENSE). */

/* The types and codes that the C files of the JNI library share. */

#ifndef KITERENDER_H
#define KITERENDER_H

#include <stdint.h>
#include <stddef.h>
#include <stdlib.h>

#ifdef _WIN32
#include <windows.h>
#define KR_EXPORT __declspec(dllexport)
#define KR_CALL __stdcall
#else
#include <dlfcn.h>
#include <sched.h>
#include <stdatomic.h>
#define KR_EXPORT __attribute__((visibility("default")))
#define KR_CALL
#endif

typedef int32_t jint;
typedef int64_t jlong;
typedef uint8_t jboolean;
typedef void *jobject;
typedef void *jclass;
typedef void *jstring;
typedef void JNIEnv;

/* The JNI version that JNI_OnLoad reports: JNI_VERSION_1_8. */
#define KR_JNI_VERSION 0x00010008

/* Codes that the Kotlin side turns into messages. Keep them equal to NativeBridge.kt. */
#define KR_OK 0
#define KR_NO_JAWT_LIBRARY -1
#define KR_NO_GET_AWT -2
#define KR_GET_AWT_FAILED -3
#define KR_NO_DRAWING_SURFACE -4
#define KR_LOCK_FAILED -5
#define KR_NO_SURFACE_INFO -6
#define KR_NOT_LOADED -7
#define KR_NO_OBJC -8
#define KR_NO_GL -9
#define KR_GL_FAILED -10
#define KR_NO_DEPTH -11

/*
 * The version of the JNI functions. NativeBridge.kt checks it when it loads the library, so raise both
 * when a function changes.
 */
#define KR_ABI_VERSION 2

#ifndef _WIN32
/* A short lock for the whole process. A holder does a few calls, so a waiter gives its time away and asks again. */
static inline void krLock(atomic_flag *lock) {
    while (atomic_flag_test_and_set_explicit(lock, memory_order_acquire)) sched_yield();
}

static inline void krUnlock(atomic_flag *lock) {
    atomic_flag_clear_explicit(lock, memory_order_release);
}
#endif

#endif
