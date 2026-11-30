import factory.FactoryDemo;
import observable.ObservableDemo;
import singleton.SingletonDemo;
import strategy.StrategyDemo;

import java.util.Scanner;

public class Demo {

    public static void main() {
        new Demo().run();
    }

    public void run() {

        System.out.println("""
                1. Singleton
                2. Observer
                3. Factory
                4. Strategy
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
            case 1 -> new SingletonDemo().demo();
            case 2 -> new ObservableDemo().demo();
            case 3 -> new FactoryDemo().demo();
            case 4 -> new StrategyDemo().demo();
            default -> System.out.println("Ogiltigt val");
        }

    }

}
