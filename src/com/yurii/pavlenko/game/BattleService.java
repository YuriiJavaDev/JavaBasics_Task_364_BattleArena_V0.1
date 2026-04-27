package com.yurii.pavlenko.game;

import com.yurii.pavlenko.characters.GameCharacter;
import com.yurii.pavlenko.characters.Mage;
import java.util.List;

public class BattleService {

    // Task 1
    public static void simulateFight(GameCharacter a, GameCharacter b) {

        if (!a.isAlive() || !b.isAlive()) {
            System.out.println("Fight cancelled: dead fighter");
            return;
        }

        System.out.println("\nFight: " + a.getName() + " vs " + b.getName());

        a.attack(b);

        if (b.isAlive()) {
            b.attack(a);
        }

        System.out.println("Result:");
        a.showInfo();
        b.showInfo();
    }

    // Task 2
    public static void healAllMages(List<GameCharacter> list) {
        for (GameCharacter c : list) {
            if (c instanceof Mage) {
                ((Mage) c).heal(15);
            }
        }
    }

    // Task 3
    public static void runTournament(List<GameCharacter> list) {

        System.out.println("\n=== TOURNAMENT ===");

        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {

                GameCharacter a = list.get(i);
                GameCharacter b = list.get(j);

                if (a.isAlive() && b.isAlive()) {
                    simulateFight(a, b);
                }
            }
        }
    }

    // Task 4
    public static void attackWeakest(Game game, GameCharacter attacker) {

        GameCharacter weakest = null;

        for (GameCharacter c : game.getAll()) {

            if (c == attacker || !c.isAlive()) continue;

            if (weakest == null || c.getHealth() < weakest.getHealth()) {
                weakest = c;
            }
        }

        if (weakest == null) {
            System.out.println("No targets available");
            return;
        }

        System.out.println(attacker.getName() + " attacks weakest target: " + weakest.getName());
        attacker.attack(weakest);
    }

    // Task 5
    public static void printBattleReport(Game game) {

        int alive = 0;
        int dead = 0;

        GameCharacter strongest = null;
        GameCharacter weakestAlive = null;

        for (GameCharacter c : game.getAll()) {

            if (c.isAlive()) {
                alive++;

                if (weakestAlive == null || c.getHealth() < weakestAlive.getHealth()) {
                    weakestAlive = c;
                }

            } else {
                dead++;
            }

            if (strongest == null || c.getHealth() > strongest.getHealth()) {
                strongest = c;
            }
        }

        System.out.println("\n=== BATTLE REPORT ===");
        System.out.println("Alive: " + alive);
        System.out.println("Dead: " + dead);

        if (strongest != null) {
            System.out.println("Strongest: " + strongest.getName() + " | HP: " + strongest.getHealth());
        }

        if (weakestAlive != null) {
            System.out.println("Weakest: " + weakestAlive.getName() + " | HP: " + weakestAlive.getHealth());
        }
    }
}