package messageQueue;

import java.util.concurrent.BlockingQueue;

public class Consumer implements Runnable {
    private final BlockingQueue<Message> queue;
    private final String name;

    public Consumer(BlockingQueue<Message> queue, String name) {
        this.queue = queue;
        this.name = name;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Message msg = queue.take();
                System.out.printf("[%s] Received: %s%n", name, msg);
                Thread.sleep(150); // Имитация обработки
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.printf("[%s] Consumer stopped%n", name);
    }
}
