package threads;

public class Main {
    public static void main(String[] args) {
        Thread t1 = new Thread(new PingPong("Ping"));
        Thread t2 = new Thread(new PingPong("Pong"));

        t1.start();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        t2.start();
    }
}