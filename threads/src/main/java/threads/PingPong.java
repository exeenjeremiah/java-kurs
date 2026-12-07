package threads;

public class PingPong implements Runnable {
    private final String word;

    public PingPong(String word) {
        this.word = word;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < 10; i++) {
                System.out.println(word);
                Thread.sleep(2000);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}