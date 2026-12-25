package io.github.zalexei.bluetooth_serial_next

import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import kotlin.test.Test
import kotlin.test.assertTrue

class BackgroundExecutorTest {
    @Test
    fun `runs tasks`() {
        val ran = CountDownLatch(1)
        val executor = backgroundExecutor()
        executor.execute(ran::countDown)
        assertTrue(ran.await(5, TimeUnit.SECONDS))
        executor.shutdown()
    }

    /** A connect that ends after the engine went away still closes its socket. */
    @Test
    fun `runs tasks that come after the shutdown`() {
        val ran = CountDownLatch(1)
        val executor = backgroundExecutor()
        executor.shutdown()
        executor.execute(ran::countDown)
        assertTrue(ran.await(5, TimeUnit.SECONDS))
    }
}
