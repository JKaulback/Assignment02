package OrderProcessingSystem;

public abstract class EmailService {
    
    public static void sendOrderConfirmationEmail(Order order) {
        // Simulating sending an email
        System.out.println("Sending order confirmation email for Order: " + order.getOrderID());
    }

}
