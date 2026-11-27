import java.util.concurrent.Semaphore;

class Main {
    static Semaphore coordinator = new Semaphore(1, true);

    static void process(int id) {
        try {
            System.out.println("Process " + id + " requesting access");
            coordinator.acquire();

            System.out.println("Process " + id + " entered CS");
            Thread.sleep(1000);
            System.out.println("Process " + id + " exited CS");

            coordinator.release();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 3; i++) {
            int id = i;
            new Thread(() -> process(id)).start();
        }
    }
}
