package strategy;

import java.util.Scanner;

public class StrategyDemo {

    public void demo() {

        KlarnaStrategy ks = new KlarnaStrategy("martin@epost.nu", "123 45");
        CreditCardStrategy ccs = new CreditCardStrategy(
                "Martin Haagen",
                "4111 1111 1111 1111",
                "432",
                "12/29"
        );

        Scanner sc = new Scanner(System.in);
        System.out.printf("Välj 1 för Klarna, välj 2 för Kreditkort: ");
        int i = sc.nextInt();
        ShoppingContext checkout1 = switch(i) {
            case 1 -> new ShoppingContext(ks);
            case 2 -> new ShoppingContext(ccs);
            default -> null;
        };

        System.out.printf("Hur mycket skall betalas: ");
        i = sc.nextInt();
        checkout1.executeStrategy(i);

    }

}
