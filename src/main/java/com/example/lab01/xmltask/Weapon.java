package com.example.lab01.xmltask;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("myWeapon") // Оголошуємо бін і даємо йому ім'я
public class Weapon {

    @Value("${game.weapon.name}") // Spring сам вставить значення сюди
    private String model;

    // Сеттер більше не потрібен для @Value, але можна залишити
    public void setModel(String model) {
        this.model = model;
    }

    @Override
    public String toString() {
        return "Weapon: " + model;
    }
}