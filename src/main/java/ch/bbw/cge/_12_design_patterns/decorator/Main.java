package ch.bbw.cge._12_design_patterns.decorator;

public class Main {
    public static void main(String[] args) {
        Weapon plainSword = new Sword();
        Weapon fireSword = new FireEnchantment(new Sword());
        Weapon plainSpear = new Spear();
        Weapon fireSpear = new FireEnchantment(new Spear());
        Weapon plainKnife = new Knife();
        Weapon poisonKnife = new PoisonEnchantment(new Knife());
        Weapon plainHammer = new Hammer();
        Weapon poisonHammer = new PoisonEnchantment(new Hammer());
        Weapon poisonFireBow = new FireEnchantment(new PoisonEnchantment(new Bow()));
        Weapon ultimateSword = new SharpnessEnchantment(
                new FireEnchantment(
                        new FireEnchantment(
                                new PoisonEnchantment(new Sword()))));

        System.out.println("--- Inventory ---");
        attack(plainSword);
        attack(fireSword);
        attack(plainSpear);
        attack(fireSpear);
        attack(plainKnife);
        attack(poisonKnife);
        attack(poisonFireBow);
        attack(ultimateSword);
        attack(plainHammer);
        attack(poisonHammer);

        System.out.println();
        System.out.println("--- Enchanting a weapon at runtime ---");
        Weapon playerWeapon = new Bow();
        attack(playerWeapon);
        playerWeapon = new SharpnessEnchantment(playerWeapon);
        attack(playerWeapon);
        playerWeapon = new FireEnchantment(playerWeapon);
        attack(playerWeapon);
    }

    // The client only knows the Weapon interface. It works the same for plain and enchanted weapons.
    private static void attack(Weapon weapon) {
        System.out.println(weapon.getDescription() + " hits for " + weapon.getDamage() + " damage");
    }
}
