package ch.bbw.cge._12_design_patterns.strategy;


public class Main {

    public static void main(String[] args) {

        PaymentProcessor processor = new PaymentProcessor();

        processor.setStrategy(new CreditCardPayment());
        processor.processPayment(50.00);
    }
}
