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
    private double shippingCost;
    private double discount;          // cumulative discount applied by PriceObserver
    private List<OrderObserver> observers;

    public Order(int id) {
        this.id           = id;
        this.itemCount    = 0;
        this.itemCost     = 0.0;
        this.shippingCost = 10.0;
        this.discount     = 0.0;
        this.observers    = new ArrayList<>();
    }

    public void attach(OrderObserver observer) { observers.add(observer); }
    public void detach(OrderObserver observer) { observers.remove(observer); }

    private void notifyObservers() {
        for (OrderObserver observer : observers) {
            observer.update(this);
        }
    }

    public void addItem(double price) {
        this.itemCount++;
        this.itemCost += price;
        this.discount  = 0.0;   // reset discount each time; observers will re-apply
        notifyObservers();
    }

    // totalPrice is always derived: itemCost + shipping - discount
    public double getTotalPrice() {
        return itemCost + shippingCost - discount;
    }

    public int    getId()           { return id; }
    public int    getCount()        { return itemCount; }
    public double getItemCost()     { return itemCost; }
    public double getShippingCost() { return shippingCost; }
    public double getDiscount()     { return discount; }

    /** Called by PriceObserver to register a discount. */
    public void setDiscount(double discount) {
        this.discount = discount;
    }

    /** Called by QuantityObserver to set shipping; total auto-recalculates. */
    public void setShippingCost(double shippingCost) {
        this.shippingCost = shippingCost;
    }

    @Override
    public String toString() {
        return String.format(
            "Order #%d | Items: %d | Item Cost: $%.2f | Shipping: $%.2f | Discount: $%.2f | Total: $%.2f",
            id, itemCount, itemCost, shippingCost, discount, getTotalPrice()
        );
    }
}
