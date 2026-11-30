package ch.bbw.cge._12_design_patterns.decorator;

public class FireEnchantment extends WeaponDecorator {
    private static final int EXTRA_DAMAGE = 5;

    public FireEnchantment(Weapon wrappedWeapon) {
        super(wrappedWeapon);
    }

    // The enchantment does not know what it wraps. It only adds its own part to the result of the inner weapon.
    @Override
    public String getDescription() {
        return super.getDescription() + " + fire";
    }

    @Override
    public int getDamage() {
        return super.getDamage() + EXTRA_DAMAGE;
    }
}
