package ch.bbw.cge._12_design_patterns.observer;

// The Subject only knows this interface, never the concrete observers.
public interface OrderObserver {

    void update(String orderId, OrderStatus newStatus);
}
