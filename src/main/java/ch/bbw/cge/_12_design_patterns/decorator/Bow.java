package ch.bbw.cge._12_design_patterns.decorator;

public class Bow implements Weapon {
    @Override
    public String getDescription() {
        return "Bow";
    }

    @Override
    public int getDamage() {
        return 7;
    }
}
