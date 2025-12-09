package com.example.lab01.xmltask; // <--- Цей рядок критично важливий!

public class GameSession {
    private Character character;

    public void setCharacter(Character character) {
        this.character = character;
    }

    public void startGame() {
        System.out.println("--- XML LAB STARTED ---");
        if (character != null) {
            character.showInventory();
        } else {
            System.out.println("Error: Character not initialized!");
        }
        System.out.println("-----------------------");
    }
}