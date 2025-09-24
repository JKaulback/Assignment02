package OrderProcessingSystem;

// Responsible for managing the order cost
public abstract class OrderCostCalculator {

    public static double calculateTotalCost(Order order) {
        double totalCost = 0;
        for (Item item : order.getItems()) {
            totalCost += item.getPrice();
        }
        return totalCost;
    }

    public static double getDiscountedPrice(Discount discount, Order order) {
        double totalCost = OrderCostCalculator.calculateTotalCost(order);
        if (discount != null && totalCost > 0) {
            totalCost -= totalCost * (discount.getPercentage() / 100.0);
        }
        return totalCost;
    }

}
