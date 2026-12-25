// Copyright 2026 Alexei Zalogin. Use of this source code is governed by the MIT license in the LICENSE file.
package io.github.zalexei.bluetooth_serial_next

import java.util.concurrent.ExecutorService
import java.util.concurrent.SynchronousQueue
import java.util.concurrent.ThreadPoolExecutor
import java.util.concurrent.TimeUnit

/**
 * A cached thread pool that still runs what comes after its shutdown, each
 * task on a thread of its own. A connect may end after the engine went away,
 * and its socket must be closed then; the usual pool would throw on the main
 * thread instead, which crashes the app.
 */
internal fun backgroundExecutor(): ExecutorService {
    fun thread(task: Runnable) = Thread(task, "bluetooth_serial_next")
    return ThreadPoolExecutor(
        0,
        Int.MAX_VALUE,
        60,
        TimeUnit.SECONDS,
        SynchronousQueue(),
        ::thread,
    ) { task, _ -> thread(task).start() }
}
