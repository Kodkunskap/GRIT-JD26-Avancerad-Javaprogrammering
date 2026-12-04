public class DeadlockDemo {

    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    public static void demo() {

        Thread thread1 = new Thread(() -> {
           synchronized (lock1) {
               System.out.println("Thread1 har lock1");
               sleep(100);
               synchronized (lock2) {
                   System.out.printf("Thread1 har lock2\n");
               }
           }
        });

        Thread thread2 = new Thread(() -> {
           synchronized (lock2) {
               System.out.println("Thread2 har lock2");
               sleep(100);
               synchronized (lock1) {
                   System.out.printf("Thread2 har lock1\n");
               }
           }
        });

        // Start the thread
        thread1.start();
        thread2.start();

        System.out.println("Programmet hänger nu i en deadlock!");
        System.out.println("Kör i en annan terminal: jstack " + ProcessHandle.current().pid());
        System.out.println("Avbryt med Ctrl+C");

    }


    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {}
    }

}
