package strategy;

public class CreditCardStrategy implements PaymentStrategy {

    private String nameOnCard;
    private String cardNumber;
    private String cvv;
    private String expiryDate;

    public CreditCardStrategy(String nameOnCard, String cardNumber, String cvv, String expiryDate) {
        this.nameOnCard = nameOnCard;
        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.expiryDate = expiryDate;
    }

    @Override
    public boolean pay(int amount) {
        System.out.printf("Paid %d from %s using CreditCardStrategy\n", amount, cardNumber);
        return true;
    }
}
