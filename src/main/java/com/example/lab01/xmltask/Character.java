package com.example.lab01.xmltask;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@Table(name = "game_character") // Character - зарезервоване слово в SQL
public class Character {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // 1. One-to-One (EAGER - вантажиться одразу)
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "profile_id")
    private Profile profile;

    // 2. One-to-Many (LAZY - вантажиться тільки коли треба)
    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Weapon> weapons = new ArrayList<>();

    // 3. Many-to-Many
    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
        name = "character_guild",
        joinColumns = @JoinColumn(name = "character_id"),
        inverseJoinColumns = @JoinColumn(name = "guild_id")
    )
    private List<Guild> guilds = new ArrayList<>();

    public Character(String name) {
        this.name = name;
    }
    
    public void addWeapon(Weapon weapon) {
        weapons.add(weapon);
        weapon.setOwner(this);
    }
}