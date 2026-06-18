/**
 * Driver/Client — demonstrates the Observer pattern with 5 scenarios
 * including exact boundary conditions (cost == $200, count == 5).
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("=== E-Commerce Order System (Observer Pattern) ===\n");

        // ── Scenario 1: Small order — below both thresholds ──────────────────
        System.out.println("--- Scenario 1: Small order (3 items, total < $200) ---");
        Order order1 = new Order(1001);
        order1.attach(new PriceObserver());
        order1.attach(new QuantityObserver());
        order1.addItem(30.00);
        order1.addItem(50.00);
        order1.addItem(40.00);
        System.out.println("Final: " + order1 + "\n");

        // ── Scenario 2: Boundary — cost exactly $200 (no discount) ───────────
        System.out.println("--- Scenario 2: Boundary — itemCost exactly $200 (no discount) ---");
        Order order2 = new Order(1002);
        order2.attach(new PriceObserver());
        order2.attach(new QuantityObserver());
        order2.addItem(100.00);
        order2.addItem(100.00);
        System.out.println("Final: " + order2 + "\n");

        // ── Scenario 3: Boundary — exactly 5 items (no free shipping) ────────
        System.out.println("--- Scenario 3: Boundary — exactly 5 items (no free shipping) ---");
        Order order3 = new Order(1003);
        order3.attach(new PriceObserver());
        order3.attach(new QuantityObserver());
        for (int i = 0; i < 5; i++) order3.addItem(10.00);
        System.out.println("Final: " + order3 + "\n");

        // ── Scenario 4: Price threshold triggered (> $200, 4 items) ──────────
        System.out.println("--- Scenario 4: Price discount only (> $200, 4 items) ---");
        Order order4 = new Order(1004);
        order4.attach(new PriceObserver());
        order4.attach(new QuantityObserver());
        order4.addItem(80.00);
        order4.addItem(70.00);
        order4.addItem(60.00);
        order4.addItem(50.00);
        System.out.println("Final: " + order4 + "\n");

        // ── Scenario 5: Both thresholds triggered (> 5 items AND > $200) ─────
        System.out.println("--- Scenario 5: Both thresholds — free shipping + $20 discount ---");
        Order order5 = new Order(1005);
        order5.attach(new PriceObserver());
        order5.attach(new QuantityObserver());
        for (int i = 0; i < 6; i++) order5.addItem(40.00);
        System.out.println("Final: " + order5);

        System.out.println("\n=== End of Demonstration ===");
    }
}
