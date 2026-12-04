public class StartDemoWithInterface implements Runnable {

    @Override
    public void run() {
        System.out.println("Körs via Runnable i tråd: " + Thread.currentThread().getName());
    }

    public static void demo() {
        Thread thread1 = new Thread(new StartDemoWithInterface());
        thread1.start();
    }
}
