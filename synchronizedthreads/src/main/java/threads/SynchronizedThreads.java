package threads;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class SynchronizedThreads {

    private final Queue<Integer> queue = new LinkedList<>();
    private final Random random = new Random();
    private final Lock lock = new ReentrantLock();
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    private final int capacity = 5;
    private final int limit = 30;
    private int produced = 0;

    public void produce() {
        try {
            while (true) {
                Thread.sleep(100 + random.nextInt(101));
                lock.lock();

                try {
                    while (queue.size() == capacity && produced < limit) {
                        System.out.println("Producent czeka, pelna kolejka");
                        notFull.await();
                    }

                    if (produced == limit) {
                        return;
                    }

                    produced++;
                    queue.add(produced);

                    System.out.println(Thread.currentThread().getName()
                            + " Wyprodukowal: " + produced
                            + " Kolejka: " + queue);

                    notEmpty.signalAll();

                } finally {
                    lock.unlock();
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void consume() {
        try {
            while (true) {
                lock.lock();

                try {
                    while (queue.isEmpty() && produced < limit) {
                        System.out.println(Thread.currentThread().getName()
                                + " Czeka, pusta kolejka");

                        notEmpty.await();
                    }

                    if (queue.isEmpty()) {
                        return;
                    }

                    int product = queue.poll();
                    System.out.println(Thread.currentThread().getName()
                            + " Skonsumowal: " + product
                            + " Kolejka: " + queue);

                    notFull.signalAll();

                } finally {
                    lock.unlock();
                }
                Thread.sleep(600 + random.nextInt(301));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}