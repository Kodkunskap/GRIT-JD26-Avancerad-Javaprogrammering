import java.util.Scanner;

public class Demo {

    public static void main(String[] args) {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        System.out.printf("Datorn har %d processorer\n", availableProcessors);

        System.out.println("""
                1. Start Thread using inheritance
                2. Start Thread using interface
                3. Start Thread using lambda
                4. Stop Thread using interrupt
                5. Demo of Race Condition
                6. Demo of Deadlock
                """);
        System.out.println("Demo: ");
        Scanner sc = new Scanner(System.in);
        int i = 0;
        try {
            i = sc.nextInt();
        } catch (Exception e) {
            System.out.println("Ogiltig inmatning");
            return;
        }

        switch(i) {
            case 1:
                StartDemoWithInheritance.demo();
                break;
            case 2:
                StartDemoWithInterface.demo();
                break;
            case 3:
                StartDemoWithLambda.demo();
                break;
            case 4:
                StopThreadDemo.demo();
                break;
            case 5:
                RaceConditionDemo.demo();
                break;
            case 6:
                DeadlockDemo.demo();
                break;
            default:
                System.out.println("Ogiltigt val");
        }
        System.out.println("End!");
    }

}
