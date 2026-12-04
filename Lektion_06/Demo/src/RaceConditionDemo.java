public class RaceConditionDemo {

    private static int counter = 0;
    private static final int NUMBER_OF_ITERATIONS = 1_000_000;

    public static void demo() {

        Thread thread1 = new Thread(() -> {
            for(int i=0; i<NUMBER_OF_ITERATIONS; i++) counter++;        // Avoid race condition use incrementCounter() instead
        });

        Thread thread2 = new Thread(() -> {
            for(int i=0; i<NUMBER_OF_ITERATIONS; i++) counter++;        // Avoid race condition use incrementCounter() instead
        });

        thread1.start();
        thread2.start();

        try {
            thread1.join(); // Wait for thread1 to complete
            thread2.join(); // Wait for thread2 to complete
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Förväntat resultat 2 000 000");
        System.out.println("Faktiskt resultat " + counter);

    }

    private synchronized static void incrementCounter() {
        counter++;
    }


}
