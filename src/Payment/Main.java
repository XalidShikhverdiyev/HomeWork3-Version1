package Payment;

public class Main {
    public static void main(String[] args) {
        Payment payment1 = new CreditCardPayment(150.0, "1234567812345678");
        Payment payment2 = new CashPayment(40.5);
        Payment payment3 = new PayPalPayment(99.90, "user@example.com");

        System.out.println("--- showPaymentInfo() ---");
        payment1.showPaymentInfo();
        payment2.showPaymentInfo();
        payment3.showPaymentInfo();

        System.out.println();

        System.out.println("--- pay() ---");
        payment1.pay();
        payment2.pay();
        payment3.pay();

        System.out.println();
    }
}
