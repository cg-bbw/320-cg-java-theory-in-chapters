package ch.bbw.cge._12_design_patterns.strategy;


public class PaymentProcessor {

    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void processPayment(double amount) {
        if (strategy == null) {
            throw new IllegalStateException(
                    "No payment strategy selected."
            );
        }

        strategy.pay(amount);
    }
}
