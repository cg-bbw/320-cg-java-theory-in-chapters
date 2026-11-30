package ch.bbw.cge._12_design_patterns.strategy;


public class Main {

    public static void main(String[] args) {

        PaymentProcessor processor = new PaymentProcessor();

        processor.setStrategy(new CreditCardPayment());
        processor.processPayment(50.00);
        processor.setStrategy(new TwintPayment());
        processor.processPayment(25.00);
        processor.setStrategy(new PayPalPayment());
        processor.processPayment(100.00);
    }
}
