package ch.bbw.cge._12_design_patterns.decorator;

/**
 * Base class for all enchantments.
 * It implements Weapon (so it can be used wherever a Weapon is expected)
 * and contains a Weapon (the object it wraps). This combination is the core of the pattern.
 * Keeping the wrapped weapon and the default delegation here avoids repeating it in every enchantment.
 */
public abstract class WeaponDecorator implements Weapon {
    private final Weapon wrappedWeapon;

    protected WeaponDecorator(Weapon wrappedWeapon) {
        this.wrappedWeapon = wrappedWeapon;
    }

    @Override
    public String getDescription() {
        return wrappedWeapon.getDescription();
    }

    @Override
    public int getDamage() {
        return wrappedWeapon.getDamage();
    }
}
