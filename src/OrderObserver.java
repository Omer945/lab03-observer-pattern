/**
 * Observer interface for the Observer design pattern.
 * Defines the contract for all concrete observers.
 */
public interface OrderObserver {
    /**
     * Called when the observed Order is updated.
     * @param order the updated Order object
     */
    void update(Order order);
}
