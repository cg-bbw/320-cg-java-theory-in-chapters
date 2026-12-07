package ch.bbw.cge._12_design_patterns.decorator;

public class Spear implements Weapon {
    @Override
    public String getDescription() {
        return "Spear";
    }

    @Override
    public int getDamage() {
        return 8;
    }
}
