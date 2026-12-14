package ch.bbw.cge._12_design_patterns.observer;

public class CustomerEmailNotifier implements OrderObserver {

    private final String emailAddress;

    public CustomerEmailNotifier(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    @Override
    public void update(String orderId, OrderStatus newStatus) {
        System.out.println("[Email to " + emailAddress + "] Your order " + orderId + " is now " + newStatus);
    }
}
