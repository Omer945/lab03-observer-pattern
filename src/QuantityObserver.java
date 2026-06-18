/**
 * Concrete Observer that monitors the item quantity of an Order.
 * Sets shipping cost to $0 when the order has more than 5 items.
 */
public class QuantityObserver implements OrderObserver {

    private static final int FREE_SHIPPING_THRESHOLD = 5;

    @Override
    public void update(Order order) {
        if (order.getCount() > FREE_SHIPPING_THRESHOLD) {
            order.setShippingCost(0.0);
            System.out.println("[QuantityObserver] More than 5 items — free shipping applied!");
        } else {
            if (order.getShippingCost() != 10.0) order.setShippingCost(10.0);
            System.out.println("[QuantityObserver] Items: " + order.getCount()
                + " — standard shipping $10.00");
        }
    }
}
