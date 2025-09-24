package OrderProcessingSystem;

public class Main {
    public static void main(String[] args) {

        // Creating items and a discount
        Item item1 = new Item("Laptop", 999.99);
        Item item2 = new Item("Mouse", 19.99);
        Discount discount = new Discount(10); // 10% discount

        // Creating an order and adding items
        Order order = new Order();
        order.addItem(item1);
        order.addItem(item2);

        // Calculating gross cost
        double grossPrice = OrderCostCalculator.calculateTotalCost(order);
        System.out.println("Total Cost: " + grossPrice);

        // Calculating net price
        double netPrice = OrderCostCalculator.getDiscountedPrice(discount, order);
        if (netPrice < grossPrice ) {
            System.out.println("Discount applied. New Total: " + netPrice);
        }

        // Processing payment
        Payment payment = new Payment("Credit Card", netPrice);
        if (PaymentProcessor.processPayment(netPrice, payment)) {
            System.out.println("Payment processed successfully.");
            // Send order confirmation email
            EmailService.sendOrderConfirmationEmail(order);
        }

    }
}
