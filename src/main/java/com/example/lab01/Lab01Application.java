package com.example.lab01;

import com.example.lab01.xmltask.AppConfig;
import com.example.lab01.xmltask.GameSession;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class Lab01Application {

    public static void main(String[] args) {
        System.out.println("\n=== ЗАПУСК ЛАБОРАТОРНОЇ №2 (АНОТАЦІЇ) ===");
        
        try {
            // ЗМІНА ТУТ: Завантажуємо через клас конфігурації AppConfig
            AnnotationConfigApplicationContext context = 
                    new AnnotationConfigApplicationContext(AppConfig.class);
            
            GameSession session = context.getBean(GameSession.class);
            session.startGame();
            
            context.close();
            System.out.println("=== ЛАБОРАТОРНА №2 ЗАВЕРШЕНА ===\n");

        } catch (Exception e) {
            System.out.println("!!! ПОМИЛКА: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("=== ЗАПУСК ВЕБ-СЕРВЕРА... ===");
        SpringApplication.run(Lab01Application.class, args);
    }
}