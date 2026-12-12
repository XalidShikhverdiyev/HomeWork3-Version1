package Payment;

public abstract class Payment {

    private double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    public void showPaymentInfo() {
        System.out.println("Payment amount: " + amount);
    }

    public abstract void pay();
}
