package threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {

        SynchronizedThreads synchronizedThreads = new SynchronizedThreads();

        int producers = 1;
        int consumers = 3;

        ExecutorService executorService = Executors.newFixedThreadPool(producers + consumers);

        for (int i = 0; i < producers; i++) {
            executorService.execute(synchronizedThreads::produce);
        }

        for (int i = 0; i < consumers; i++) {
            executorService.execute(synchronizedThreads::consume);
        }
        executorService.shutdown();
    }
}