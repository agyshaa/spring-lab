package com.example.lab01.xmltask;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect     // Кажемо, що це Аспект
@Component  // Кажемо, що це Бін (щоб Spring його знайшов)
public class GameLoggingAspect {

    // --- 1. POINTCUTS (Точки перехоплення) ---

    // Точка 1: Спрацює на метод startGame()
    @Pointcut("execution(* com.example.lab01.xmltask.GameSession.startGame(..))")
    public void gameStartMethod() {}

    // Точка 2: Спрацює на метод showInventory()
    @Pointcut("execution(* com.example.lab01.xmltask.Character.showInventory(..))")
    public void inventoryMethod() {}

    // Точка 3: Спрацює на ВСІ методи в пакеті xmltask
    @Pointcut("within(com.example.lab01.xmltask..*)")
    public void allMethods() {}


    // --- 2. ADVICES (Дії) ---

    // Дія 1: @Before - пишемо лог ПЕРЕД стартом гри
    @Before("gameStartMethod()")
    public void beforeGameStart(JoinPoint joinPoint) {
        System.out.println("=== [AOP] ⚔️ Preparing world generation... (Method: " + joinPoint.getSignature().getName() + ") ===");
    }

    // Дія 2: @After - пишемо лог ПІСЛЯ перегляду інвентарю
    @After("inventoryMethod()")
    public void afterCheckInventory() {
        System.out.println("=== [AOP] 🎒 Inventory checked. Ready for battle! ===");
    }
    
    // Дія 3: @AfterReturning - пишемо лог, якщо будь-який метод завершився успішно
    // Використовуємо Pointcut "allMethods", але виключаємо клас AppConfig, щоб не спамити
    @AfterReturning("allMethods() && !within(com.example.lab01.xmltask.AppConfig)")
    public void logSuccess(JoinPoint joinPoint) {
        System.out.println("   -> [AOP Trace] Method finished: " + joinPoint.getSignature().getName());
    }
}