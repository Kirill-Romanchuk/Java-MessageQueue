package messageQueue;

import java.util.concurrent.BlockingQueue;

public class Producer implements Runnable {
    private final BlockingQueue<Message> queue;
    private final String name;
    private final int messageCount;

    public Producer(BlockingQueue<Message> queue, String name, int messageCount) {
        this.queue = queue;
        this.name = name;
        this.messageCount = messageCount;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < messageCount; i++) {
                Message msg = new Message(name, "Message-" + (i + 1));
                queue.put(msg);
                System.out.printf("[%s] Sent: %s%n", name, msg);
                Thread.sleep(100); // Имитация работы
            }
            System.out.printf("[%s] Finished producing messages%n", name);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}