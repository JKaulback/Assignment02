package OrderProcessingSystem;

import java.util.ArrayList;
import java.util.List;

// Responsible for managing a list of items
public class Order {

    private List<Item> items;
    private static int nextOrderID = 1000;
    private int orderID;

    public Order() {
        this.items = new ArrayList<>();
        this.orderID = Order.nextOrderID++;
    }

    public void addItem(Item item) {
        this.items.add(item);
    }

    public List<Item> getItems() {
        return this.items;
    }

    public int getOrderID() {
        return this.orderID;
    }

}