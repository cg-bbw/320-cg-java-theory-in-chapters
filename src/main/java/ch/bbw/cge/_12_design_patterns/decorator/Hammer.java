package ch.bbw.cge._12_design_patterns.decorator;

public class Hammer implements Weapon{
    @Override
    public String getDescription() {
        return "Big Black Hammer";
    }

    @Override
    public int getDamage() {
        return 11;
    }
}
