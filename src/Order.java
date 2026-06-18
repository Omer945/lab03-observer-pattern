import java.util.ArrayList;
import java.util.List;

/**
 * Publisher/Observable in the Observer design pattern.
 * Represents an e-commerce order that notifies observers on updates.
 */
public class Order {

    private int id;
    private int itemCount;
    private double itemCost;
    private double totalPrice;
    private double shippingCost;
    private List<OrderObserver> observers;

    public Order(int id) {
        this.id = id;
        this.itemCount    = 0;
        this.itemCost     = 0.0;
        this.shippingCost = 10.0;
        this.totalPrice   = 0.0;
        this.observers    = new ArrayList<>();
    }

    public void attach(OrderObserver observer) {
        observers.add(observer);
    }

    public void detach(OrderObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (OrderObserver observer : observers) {
            observer.update(this);
        }
    }

    public void addItem(double price) {
        this.itemCount++;
        this.itemCost  += price;
        this.totalPrice = this.itemCost + this.shippingCost;
        notifyObservers();
    }

    public int    getId()           { return id; }
    public int    getCount()        { return itemCount; }
    public double getItemCost()     { return itemCost; }
    public double getTotalPrice()   { return totalPrice; }
    public double getShippingCost() { return shippingCost; }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setShippingCost(double shippingCost) {
        this.shippingCost = shippingCost;
        this.totalPrice   = this.itemCost + this.shippingCost;
    }

    @Override
    public String toString() {
        return String.format(
            "Order #%d | Items: %d | Item Cost: $%.2f | Shipping: $%.2f | Total: $%.2f",
            id, itemCount, itemCost, shippingCost, totalPrice
        );
    }
}
