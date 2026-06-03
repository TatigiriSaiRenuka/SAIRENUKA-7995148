// Exercise 26: Thread Creation
// Objective: Implement multithreading.

class MessagePrinter implements Runnable {
    private final String message;
    private final int count;

    MessagePrinter(String message, int count) {
        this.message = message;
        this.count = count;
    }

    @Override
    public void run() {
        for (int i = 1; i <= count; i++) {
            System.out.println(Thread.currentThread().getName() + " [" + i + "]: " + message);
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

public class ThreadCreationDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(new MessagePrinter("Hello from Thread 1", 5), "Thread-1");
        Thread t2 = new Thread(new MessagePrinter("Hello from Thread 2", 5), "Thread-2");

        // Using lambda (anonymous Runnable)
        Thread t3 = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Lambda Thread [" + i + "]: Running lambda thread");
            }
        }, "Lambda-Thread");

        System.out.println("Starting threads...\n");
        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("\nAll threads have finished.");
    }
}
