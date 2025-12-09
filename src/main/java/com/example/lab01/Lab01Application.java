package com.example.lab01; // Перевірте, чи це відповідає вашій папці!

import com.example.lab01.xmltask.GameSession;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class Lab01Application {

    public static void main(String[] args) {
        System.out.println("\n=== ЗАПУСК ЛАБОРАТОРНОЇ №1 (XML) ===");
        
        try {
            // 1. Спочатку запускаємо Лабу 1 (XML)
            ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
            
            // Отримуємо біни
            GameSession session = context.getBean("myGameSession", GameSession.class);
            
            // Виконуємо дію
            session.startGame();
            
            // Закриваємо контекст XML
            context.close();
            System.out.println("=== ЛАБОРАТОРНА №1 ЗАВЕРШЕНА ===\n");

        } catch (Exception e) {
            System.out.println("!!! ПОМИЛКА ПРИ ЗАПУСКУ XML: " + e.getMessage());
            e.printStackTrace();
        }

        // 2. А тепер запускаємо сервер Spring Boot (щоб працювала Лаба 0-1)
        System.out.println("=== ЗАПУСК ВЕБ-СЕРВЕРА... ===");
        SpringApplication.run(Lab01Application.class, args);
    }
}