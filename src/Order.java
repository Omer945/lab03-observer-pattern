import java.util.List;

public class Order {
    private int id;
    private int itemCount;
    private double itemCost;
    private double totalPrice;
    private double shippingCost;
    private List<OrderObserver> observers;

    public Order(int id) {}
    public void attach(OrderObserver observer) {}
    public void detach(OrderObserver observer) {}
    public void addItem(double price) {}
    public int getId() { return 0; }
    public int getCount() { return 0; }
    public double getItemCost() { return 0; }
    public double getTotalPrice() { return 0; }
    public double getShippingCost() { return 0; }
    public void setTotalPrice(double totalPrice) {}
    public void setShippingCost(double shippingCost) {}
    public String toString() { return ""; }
}
