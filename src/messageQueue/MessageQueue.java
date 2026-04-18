package messageQueue;

import config.Config;

import java.util.concurrent.*;

public class MessageQueue {
    private final int numThreads;
    private final BlockingQueue<Message> queue;
    private final ExecutorService executor;

    public MessageQueue(int numThreads) {
        this.numThreads = numThreads;
        this.queue = new LinkedBlockingQueue<>();
        this.executor = Executors.newFixedThreadPool(numThreads * 2);
    }

    public void run() {
        // Запуск производителей
        for (int i = 1; i <= numThreads; i++) {
            String producerName = "Producer-" + i;
            executor.submit(new Producer(queue, producerName, Config.MESSAGES_PER_PRODUCER));
        }

        // Запуск потребителей
        for (int i = 1; i <= numThreads; i++) {
            String consumerName = "Consumer-" + i;
            executor.submit(new Consumer(queue, consumerName));
        }

        // Ожидаем завершения
        executor.shutdown();
        try {
            if (!executor.awaitTermination(Config.SHUTDOWN_TIMEOUT_SEC, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}