package com.example.lab01.xmltask;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan("com.example.lab01.xmltask") // Кажемо: "шукай біни (@Component) тут"
@PropertySource("classpath:application.properties") // Кажемо: "читай налаштування звідси"
public class AppConfig {
    // Цей клас може бути порожнім, головне - анотації зверху
}