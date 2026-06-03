// Exercise 40: Virtual Threads (Java 21)
// Objective: Use lightweight threads for scalable concurrency.

import java.util.concurrent.atomic.AtomicInteger;

public class VirtualThreadsDemo {

    static void runVirtualThreads(int count) throws InterruptedException {
        AtomicInteger completed = new AtomicInteger(0);
        long start = System.currentTimeMillis();

        Thread[] threads = new Thread[count];
        for (int i = 0; i < count; i++) {
            final int id = i;
            threads[i] = Thread.ofVirtual().unstarted(() -> {
                // Simulate lightweight work
                if (id < 5) {
                    System.out.println("Virtual Thread #" + id + " running on: "
                            + Thread.currentThread());
                }
                completed.incrementAndGet();
            });
        }

        for (Thread t : threads) t.start();
        for (Thread t : threads) t.join();

        long elapsed = System.currentTimeMillis() - start;
        System.out.println("\nCompleted " + completed.get() + " virtual threads in " + elapsed + " ms");
    }

    static void runPlatformThreads(int count) throws InterruptedException {
        AtomicInteger completed = new AtomicInteger(0);
        long start = System.currentTimeMillis();

        Thread[] threads = new Thread[count];
        for (int i = 0; i < count; i++) {
            threads[i] = Thread.ofPlatform().unstarted(completed::incrementAndGet);
        }

        for (Thread t : threads) t.start();
        for (Thread t : threads) t.join();

        long elapsed = System.currentTimeMillis() - start;
        System.out.println("Completed " + completed.get() + " platform threads in " + elapsed + " ms");
    }

    public static void main(String[] args) throws InterruptedException {
        int count = 10_000;
        System.out.println("=== Virtual Threads vs Platform Threads ===\n");

        System.out.println("--- Running " + count + " Virtual Threads ---");
        runVirtualThreads(count);

        System.out.println("\n--- Running " + count + " Platform Threads ---");
        runPlatformThreads(count);
    }
}
