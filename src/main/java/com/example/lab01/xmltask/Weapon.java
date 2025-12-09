package com.example.lab01.xmltask;

public class Weapon {
    private String model;

    public void setModel(String model) {
        this.model = model;
    }

    @Override
    public String toString() {
        return "Weapon: " + model;
    }
}