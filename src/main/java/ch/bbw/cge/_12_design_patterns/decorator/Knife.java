package ch.bbw.cge._12_design_patterns.decorator;

public class Knife implements Weapon{
    @Override
    public String getDescription() {
        return "Knife";
    }

    @Override
    public int getDamage() {
        return 3;
    }
}
