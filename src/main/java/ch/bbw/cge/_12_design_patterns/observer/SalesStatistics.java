package ch.bbw.cge._12_design_patterns.observer;

public class SalesStatistics implements OrderObserver {

    private int deliveredOrders;

    @Override
    public void update(String orderId, OrderStatus newStatus) {
        if (newStatus == OrderStatus.DELIVERED) {
            deliveredOrders++;
            System.out.println("[Statistics] Delivered orders so far: " + deliveredOrders);
        }
    }
}
