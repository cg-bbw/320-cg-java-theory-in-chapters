package ch.bbw.cge._12_design_patterns.decorator;

/**
 * Common interface for plain weapons and for enchantments.
 * Because both implement it, a client cannot tell whether a weapon is wrapped or not.
 */
public interface Weapon {
    String getDescription();

    int getDamage();
}
