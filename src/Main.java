/**
 * Driver/Client class to demonstrate the Observer design pattern.
 * Simulates an e-commerce scenario where orders are created and updated.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("=== E-Commerce Order System (Observer Pattern) ===\n");

        // --- Scenario 1: Small order (3 items, total < $200) ---
        System.out.println("--- Scenario 1: Small order (3 items, total < $200) ---");
        Order order1 = new Order(1001);
        order1.attach(new PriceObserver());
        order1.attach(new QuantityObserver());
        order1.addItem(30.00);
        order1.addItem(50.00);
        order1.addItem(40.00);
        System.out.println("Final: " + order1 + "\n");

        // --- Scenario 2: Expensive order (total > $200, 4 items) ---
        System.out.println("--- Scenario 2: Expensive order (total > $200, 4 items) ---");
        Order order2 = new Order(1002);
        order2.attach(new PriceObserver());
        order2.attach(new QuantityObserver());
        order2.addItem(80.00);
        order2.addItem(70.00);
        order2.addItem(60.00);
        order2.addItem(50.00);
        System.out.println("Final: " + order2 + "\n");

        // --- Scenario 3: > 5 items AND > $200 ---
        System.out.println("--- Scenario 3: Large order (> 5 items AND > $200) ---");
        Order order3 = new Order(1003);
        order3.attach(new PriceObserver());
        order3.attach(new QuantityObserver());
        for (int i = 0; i < 6; i++) order3.addItem(40.00);
        System.out.println("Final: " + order3);

        System.out.println("\n=== End of Demonstration ===");
    }
}
