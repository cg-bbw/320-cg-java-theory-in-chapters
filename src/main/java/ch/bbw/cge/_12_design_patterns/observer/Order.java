package ch.bbw.cge._12_design_patterns.observer;

import java.util.ArrayList;
import java.util.List;

// The Subject: it owns the state and informs all registered observers when the state changes.
public class Order {

    private final String orderId;
    private OrderStatus status = OrderStatus.PLACED;
    private final List<OrderObserver> observers = new ArrayList<>();

    public Order(String orderId) {
        this.orderId = orderId;
    }

    public void attach(OrderObserver observer) {
        observers.add(observer);
    }

    public void detach(OrderObserver observer) {
        observers.remove(observer);
    }

    public void setStatus(OrderStatus newStatus) {
        this.status = newStatus;
        notifyObservers();
    }

    public OrderStatus getStatus() {
        return status;
    }

    private void notifyObservers() {
        // Iterate over a copy so an observer may detach itself during the notification.
        for (OrderObserver observer : new ArrayList<>(observers)) {
            observer.update(orderId, status);
        }
    }
}
