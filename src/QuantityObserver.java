/**
 * Concrete Observer — sets shipping to $0 when item count > 5.
 */
public class QuantityObserver implements OrderObserver {

    private static final int FREE_SHIPPING_THRESHOLD = 5;

    @Override
    public void update(Order order) {
        if (order.getCount() > FREE_SHIPPING_THRESHOLD) {
            order.setShippingCost(0.0);
            System.out.printf("[QuantityObserver] %d items > 5 — free shipping! Total: $%.2f%n",
                order.getCount(), order.getTotalPrice());
        } else {
            order.setShippingCost(10.0);
            System.out.printf("[QuantityObserver] %d items — standard shipping $10.00. Total: $%.2f%n",
                order.getCount(), order.getTotalPrice());
        }
    }
}
