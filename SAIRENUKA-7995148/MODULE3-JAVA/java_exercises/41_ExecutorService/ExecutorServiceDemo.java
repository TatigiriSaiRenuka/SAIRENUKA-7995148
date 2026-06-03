// Exercise 41: Executor Service and Callable
// Objective: Use concurrency utilities.

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorServiceDemo {

    // A Callable that simulates work and returns a result
    static class SquareTask implements Callable<Integer> {
        private final int number;

        SquareTask(int number) {
            this.number = number;
        }

        @Override
        public Integer call() throws Exception {
            Thread.sleep(100); // Simulate processing
            int result = number * number;
            System.out.println(Thread.currentThread().getName() +
                               " computed " + number + "^2 = " + result);
            return result;
        }
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        int poolSize = 4;
        ExecutorService executor = Executors.newFixedThreadPool(poolSize);

        System.out.println("Submitting tasks to thread pool of size " + poolSize + "...\n");

        List<Future<Integer>> futures = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            futures.add(executor.submit(new SquareTask(i)));
        }

        System.out.println("\nCollecting results:");
        int total = 0;
        for (int i = 0; i < futures.size(); i++) {
            int result = futures.get(i).get();  // blocks until result is ready
            total += result;
        }

        System.out.println("\nSum of all squares (1² to 10²): " + total);

        executor.shutdown();
        System.out.println("Executor shut down.");
    }
}
