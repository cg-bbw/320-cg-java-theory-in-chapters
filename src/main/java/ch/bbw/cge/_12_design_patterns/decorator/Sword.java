package ch.bbw.cge._12_design_patterns.decorator;

public class Sword implements Weapon {
    @Override
    public String getDescription() {
        return "Sword";
    }

    @Override
    public int getDamage() {
        return 10;
    }
}
