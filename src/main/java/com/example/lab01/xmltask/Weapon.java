package com.example.lab01.xmltask;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Weapon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String model;

    @ManyToOne
    @JoinColumn(name = "character_id")
    private Character owner;

    public Weapon(String model) {
        this.model = model;
    }

    @Override
    public String toString() {
        return "Weapon{id=" + id + ", model='" + model + "'}";
    }
}