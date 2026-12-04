public class StartDemoWithInheritance extends Thread {

    @Override
    public void run() {
        System.out.println("Tråd körs: " + Thread.currentThread().getName());

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Tråden är färdig!");
    }


    public static void demo() {
        StartDemoWithInheritance thread1 = new StartDemoWithInheritance();
        thread1.start();
    }


}
