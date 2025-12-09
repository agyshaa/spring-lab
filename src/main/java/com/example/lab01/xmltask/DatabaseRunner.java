package com.example.lab01.xmltask;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DatabaseRunner implements CommandLineRunner {

    private final CharacterRepository repository;

    public DatabaseRunner(CharacterRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        System.out.println("\n=== LAB 4: DATABASE START ===");

        Character hero = new Character("Valde");
        hero.setProfile(new Profile("valde@game.com", "Online"));
        hero.addWeapon(new Weapon("Sword of Truth"));
        hero.getGuilds().add(new Guild("Warriors"));

        repository.save(hero);
        System.out.println(">> User saved with ID: " + hero.getId());

        Character fetched = repository.findById(hero.getId()).orElseThrow();
        System.out.println(">> Loaded: " + fetched.getName());
        System.out.println(">> Profile (Eager): " + fetched.getProfile().getEmail());
        System.out.println(">> Weapons (Lazy): " + fetched.getWeapons().size());
        
        System.out.println("=== LAB 4 FINISHED ===\n");
    }
}