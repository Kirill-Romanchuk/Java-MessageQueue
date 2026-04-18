package config;

/**
 * Конфигурационный класс с настройками программы.
 */
public final class Config {
    // Количество потоков производителей/потребителей
    public static final int NUM_THREADS = 4;

    // Количество сообщений, которое каждый производитель отправит
    public static final int MESSAGES_PER_PRODUCER = 10;

    // Максимальное время ожидания завершения работы в секундах
    public static final int SHUTDOWN_TIMEOUT_SEC = 5;

    // Размер пула потоков
    public static final int THREAD_POOL_SIZE_MULTIPLIER = 2;
}
