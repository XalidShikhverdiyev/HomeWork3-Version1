package Payment;

public class CreditCardPayment extends Payment {

    private String cardNumber;

    public CreditCardPayment(double amount, String cardNumber) {
        super(amount);
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay() {
        String lastFour = cardNumber.substring(cardNumber.length() - 4);
        System.out.println("Paid " + getAmount() + " by credit card ending in " + lastFour + ".");
    }
}
