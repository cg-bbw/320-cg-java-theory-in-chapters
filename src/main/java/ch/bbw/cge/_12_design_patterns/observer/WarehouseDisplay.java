package ch.bbw.cge._12_design_patterns.observer;

public class WarehouseDisplay implements OrderObserver {

    @Override
    public void update(String orderId, OrderStatus newStatus) {
        if (newStatus == OrderStatus.PLACED) {
            System.out.println("[Warehouse] New order " + orderId + " must be packed");
        }
    }
}
