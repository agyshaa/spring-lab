package com.example.lab01.xmltask;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("myGameSession")
public class GameSession {
    
    @Autowired
    private Character character;

    // Метод, який запуститься автоматично ПІСЛЯ створення біна
    @PostConstruct
    public void init() {
        System.out.println(">> [INIT METHOD] GameSession is preparing...");
    }

    public void startGame() {
        System.out.println("--- ANNOTATION LAB STARTED ---");
        if (character != null) {
            character.showInventory();
        }
        System.out.println("------------------------------");
    }

    // Метод, який запуститься ПЕРЕД закриттям програми
    @PreDestroy
    public void cleanup() {
        System.out.println(">> [DESTROY METHOD] Cleaning up resources...");
    }
} 