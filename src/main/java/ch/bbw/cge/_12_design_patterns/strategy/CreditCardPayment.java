package ch.bbw.cge._12_design_patterns.strategy;

public class CreditCardPayment implements PaymentStrategy{

    @Override
    public void pay(double amount){
        System.out.println("Paid CHF " + amount + " with Credit Card.");
    }
}
