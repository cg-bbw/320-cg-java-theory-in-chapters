package ch.bbw.cge._12_design_patterns.observer;

public class Main {

    public static void main(String[] args) {
        Order order = new Order("A-1001");

        OrderObserver emailNotifier = new CustomerEmailNotifier("customer@example.com");
        order.attach(emailNotifier);
        order.attach(new WarehouseDisplay());
        order.attach(new SalesStatistics());

        System.out.println("--- Order is placed and packed ---");
        order.setStatus(OrderStatus.PLACED);
        order.setStatus(OrderStatus.PACKED);

        System.out.println("--- Customer unsubscribes from emails ---");
        order.detach(emailNotifier);

        System.out.println("--- Order is shipped and delivered ---");
        order.setStatus(OrderStatus.SHIPPED);
        order.setStatus(OrderStatus.DELIVERED);
    }
}
