package ch.bbw.cge._12_design_patterns.strategy;
public class TwintPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.println(
                "Paid CHF " + amount + " with TWINT."
        );
    }
}
