package strategy;

public class ShoppingContext {

    private PaymentStrategy paymentStrategy;

    public ShoppingContext(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void executeStrategy(int amount) {
        paymentStrategy.pay(amount);
    }
}
