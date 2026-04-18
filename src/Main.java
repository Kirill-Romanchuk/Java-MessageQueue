import messageQueue.MessageQueue;

public class Main {
    public static void main(String[] args) {
        if ((args.length != 1) && (Integer.parseInt(args[0]) <= 0)) {
            System.out.println("Args entered incorrectly");
            return;
        }

        try {
            int numThreads = Integer.parseInt(args[0]);
            MessageQueue mq = new MessageQueue(numThreads);
            mq.run();
        } catch (NumberFormatException e) {
            System.out.println("Please provide a valid number for thread count");
        }
    }
}