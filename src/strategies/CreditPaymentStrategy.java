package strategies;

public class CreditPaymentStrategy implements PaymentStrategy {
    private String cardNumber;

    public CreditPaymentStrategy(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paying " + amount + " from Card: " + cardNumber);
    }
}
