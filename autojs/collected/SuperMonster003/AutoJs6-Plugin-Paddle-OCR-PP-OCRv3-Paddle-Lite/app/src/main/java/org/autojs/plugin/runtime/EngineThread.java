package org.autojs.plugin.runtime;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * Runs every engine call on one long-lived thread, in the order the calls arrive.
 * Paddle Lite keeps per-thread native state: the detector warm-up only covers the thread it ran on,
 * and a binder thread that had only seen small inputs crashed with SIGSEGV on a large one.
 * The thread starts with the first call and stays for the life of the process.
 */
public final class EngineThread {

    private final ExecutorService executor;

    public EngineThread(String name) {
        executor = Executors.newSingleThreadExecutor(runnable -> {
            Thread thread = new Thread(runnable, name);
            thread.setDaemon(true);
            return thread;
        });
    }

    /** Waits for the task and rethrows its unchecked exception or error unchanged. */
    public <T> T call(Callable<T> task) {
        Future<T> future = executor.submit(task);
        try {
            return future.get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while waiting for the engine thread", e);
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException) {
                throw (RuntimeException) cause;
            }
            if (cause instanceof Error) {
                throw (Error) cause;
            }
            throw new IllegalStateException(cause);
        }
    }
}
