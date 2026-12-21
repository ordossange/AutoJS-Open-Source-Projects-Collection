package org.autojs.plugin.runtime;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class EngineThreadTest {

    private static final int SMALL = 57;
    private static final int LARGE = 1500;

    /** Crashes like the native detector: a thread that has only seen small inputs must not get a large one. */
    private static final class ThreadBoundDetector {
        private final ThreadLocal<Integer> largestInput = ThreadLocal.withInitial(() -> 0);
        final Set<Thread> threads = ConcurrentHashMap.newKeySet();
        final AtomicInteger active = new AtomicInteger();
        final AtomicBoolean overlapped = new AtomicBoolean();

        int detect(int height) {
            if (active.incrementAndGet() != 1) {
                overlapped.set(true);
            }
            threads.add(Thread.currentThread());
            int largest = largestInput.get();
            if (largest != 0 && largest < height) {
                throw new AssertionError("large input after small inputs on one thread");
            }
            largestInput.set(Math.max(largest, height));
            active.decrementAndGet();
            return height;
        }
    }

    @Test
    public void callersTakingTurnsWithSmallAndLargeInputsShareOneThread() throws Exception {
        EngineThread engineThread = new EngineThread("engine-test");
        ThreadBoundDetector detector = new ThreadBoundDetector();
        // The first call warms up with the largest input, as the engine does on its first detection.
        assertEquals(LARGE, (int) engineThread.call(() -> detector.detect(LARGE)));

        int callers = 8;
        CountDownLatch start = new CountDownLatch(1);
        Set<Throwable> failures = ConcurrentHashMap.newKeySet();
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < callers; i++) {
            int caller = i;
            Thread thread = new Thread(() -> {
                try {
                    start.await();
                    for (int call = 0; call < 50; call++) {
                        int height = (caller + call) % 2 == 0 ? SMALL : LARGE;
                        assertEquals(height, (int) engineThread.call(() -> detector.detect(height)));
                    }
                } catch (Throwable e) {
                    failures.add(e);
                }
            });
            threads.add(thread);
            thread.start();
        }
        start.countDown();
        for (Thread thread : threads) {
            thread.join();
        }

        assertEquals(Set.of(), failures);
        assertEquals(1, detector.threads.size());
        assertFalse(threads.containsAll(detector.threads));
        assertFalse(detector.overlapped.get());
    }

    @Test
    public void exceptionsReachTheCallerUnchangedAndTheThreadSurvives() throws Exception {
        EngineThread engineThread = new EngineThread("engine-test");
        Thread first = engineThread.call(Thread::currentThread);

        IllegalStateException runtime = new IllegalStateException("decode image failed");
        assertSame(runtime, assertThrows(IllegalStateException.class, () -> engineThread.call(() -> {
            throw runtime;
        })));
        OutOfMemoryError error = new OutOfMemoryError();
        assertSame(error, assertThrows(OutOfMemoryError.class, () -> engineThread.call(() -> {
            throw error;
        })));
        Exception checked = new Exception("checked");
        assertSame(checked, assertThrows(IllegalStateException.class, () -> engineThread.call(() -> {
            throw checked;
        })).getCause());

        assertSame(first, engineThread.call(Thread::currentThread));
    }
}
