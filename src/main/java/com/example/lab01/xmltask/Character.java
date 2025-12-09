package com.example.lab01.xmltask;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("myCharacter")
public class Character {
    private final Weapon weapon;

    // Впроваджуємо залежність через конструктор
    @Autowired 
    public Character(Weapon weapon) {
        this.weapon = weapon;
    }

    public void showInventory() {
        System.out.println("Character is holding -> " + weapon);
    }
}