public class StartDemoWithLambda {

    public static void demo(){

        Thread thread1 = new Thread(() -> {
            System.out.println("Lambda tråd körs: " + Thread.currentThread().getName());
        });
        thread1.start();

    }

}
