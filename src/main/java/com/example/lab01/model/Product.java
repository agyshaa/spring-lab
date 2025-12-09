package com.example.lab01.model; // Змініть на ваш пакет, якщо інший

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // Генерує геттери, сеттери, toString, equals, hashcode
@AllArgsConstructor // Конструктор з усіма полями
@NoArgsConstructor  // Порожній конструктор
public class Product {
    private Long id;
    private String name;
    private double price;
}