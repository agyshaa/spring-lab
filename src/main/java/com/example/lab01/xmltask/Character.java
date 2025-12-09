package com.example.lab01.xmltask;

public class Character {
    private Weapon weapon;

    public Character(Weapon weapon) {
        this.weapon = weapon;
    }

    public void showInventory() {
        System.out.println("Character is holding -> " + weapon);
    }
}