package strategy;

public class KlarnaStrategy implements PaymentStrategy {

    private String email;
    private String zipCode;

    public KlarnaStrategy(String email, String zipCode) {
        this.email = email;
        this.zipCode = zipCode;
    }

    @Override
    public boolean pay(int amount) {
        System.out.printf("Paid %d from %s using KlarnaStrategy\n", amount, email);
        return true;
    }
}
