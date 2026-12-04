public class StopThreadDemo {


    public static void demo() {

        Thread thread = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                System.out.printf("Arbetar... ");
                try {
                    Thread.sleep(500);
                } catch(InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            System.out.println("Tråden är färdig!");
        });
        thread.start();
        System.out.println("Tråd startad - sover 3 sekunder");

        try {
            Thread.sleep(3000);
            thread.interrupt();
            thread.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Avslutar!");
    }


}


