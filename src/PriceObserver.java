/**
 * Concrete Observer that monitors the total price of an Order.
 * Applies a $20 discount when the order cost exceeds $200.
 */
public class PriceObserver implements OrderObserver {

    private static final double DISCOUNT_THRESHOLD = 200.0;
    private static final double DISCOUNT_AMOUNT    =  20.0;

    @Override
    public void update(Order order) {
        if (order.getItemCost() > DISCOUNT_THRESHOLD) {
            double discounted = order.getTotalPrice() - DISCOUNT_AMOUNT;
            order.setTotalPrice(discounted);
            System.out.println("[PriceObserver] Order cost exceeds $200 — $20 discount applied. New total: $"
                + String.format("%.2f", discounted));
        }
    }
}
