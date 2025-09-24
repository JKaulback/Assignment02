package OrderProcessingSystem;

public abstract class PaymentProcessor {

    public static boolean processPayment(double netPrice, Payment payment) {
        // Simulating payment processing
        if (payment.getAmount() >= netPrice) {
            // Payment successful
            return true;
        }
        // Payment failed
        return false;
    }
}

