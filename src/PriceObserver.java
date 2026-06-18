/**
 * Concrete Observer — applies a $20 discount when itemCost > $200.
 */
public class PriceObserver implements OrderObserver {

    private static final double DISCOUNT_THRESHOLD = 200.0;
    private static final double DISCOUNT_AMOUNT    =  20.0;

    @Override
    public void update(Order order) {
        if (order.getItemCost() > DISCOUNT_THRESHOLD) {
            order.setDiscount(DISCOUNT_AMOUNT);
            System.out.printf("[PriceObserver] itemCost $%.2f > $200 — $20 discount applied. Total: $%.2f%n",
                order.getItemCost(), order.getTotalPrice());
        } else {
            order.setDiscount(0.0);
        }
    }
}
