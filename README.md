## Battle Arena System: OOP & Polymorphism (JavaBasics_Task_364_BattleArena)

### 📖 Description
This project simulates a simple **Battle Arena** where different types of characters interact through combat mechanics. It demonstrates core **Object-Oriented Programming principles** such as **inheritance, polymorphism, abstraction, and interface-based design**.

All characters share common behavior (health, attack capability), while specific roles (Warrior, Mage, Robot) define their unique combat styles. The system is designed to be extensible and flexible, allowing new character types and abilities to be added without modifying existing logic.

---

### 📋 Requirements Compliance
- **Abstract Base Class**: Implemented `GameCharacter` as a shared foundation for all characters.
- **Encapsulation**: Each character maintains its own state (`name`, `health`) with controlled access.
- **Polymorphism**: All characters interact via the same `attack()` method.
- **Interface Usage**: Defined `Attackable` and `Healable` to represent abilities.
- **Selective Behavior**: Only certain classes (e.g., `Mage`) implement healing functionality.
- **Combat Simulation**: Battles between characters with status checks have been implemented.
- **Game Management**: `Game` class handles character storage and access.
- **Task Execution Layer**: All battle logic and operations are centralized in a dedicated service layer.
---

### 🚀 Architectural Stack
- Java 8+
- OOP Principles (Inheritance, Abstraction, Polymorphism)
- Interface-based Design
- Layered Structure (App → Runner → Service → Model)

---

### 🏗️ Implementation Details

#### 🔹 Core Components

- **GameCharacter (abstract class)**  
  Base class defining shared properties and behavior:
    - health management
    - alive status
    - basic info display

- **Attackable (interface)**  
  Defines combat capability via `attack()` method.

- **Healable (interface)**  
  Defines healing behavior via `heal()` method.

---

#### 🔹 Character Implementations

- **Warrior**
    - High health
    - Strong melee attack

- **Mage**
    - Moderate health
    - Strong attack
    - Ability to heal

- **Robot**
    - Highest health
    - Stable ranged attack

---

#### 🔹 Game Layer

- **Game**
    - Stores all characters
    - Provides access and display functionality

- **BattleService**
    - Contains all battle-related logic:
        - fight simulation
        - tournament execution
        - healing logic
        - weakest target selection
        - battle report generation

- **GameRunner**
    - Initializes characters
    - Executes the game script
    - Delegates execution of logic to the service

- **BattleArenaApp**
    - Entry point of the application
    - Starts the program

---

### ⚔️ Key Features

- **Fight Simulation**
    - Characters attack each other in turn
    - Dead characters cannot fight

- **Tournament Mode**
    - Each character fights every other character once

- **Healing System**
    - Only `Mage` can restore health

- **Smart Targeting**
    - Ability to attack the weakest alive opponent

- **Battle Reporting**
    - Displays:
        - alive/dead count
        - strongest character
        - weakest alive character

---

### 🧠 Design Highlights

- **Separation of Concerns**
    - Logic is separated from entry point (`BattleArenaApp`)
    - Business logic is centralized in `BattleService`

- **Extensibility**
    - New character types can be added easily
    - New abilities can be introduced via interfaces

- **Polymorphic Behavior**
    - All interactions are performed through base types (`GameCharacter`, `Attackable`)

---

### ▶️ How to Run

1. Compile the project
2. Run:

```bash
BattleArenaApp
```

## 📋 Expected result
```text
=== START ===
Warrior Thor | HP: 120
Mage Merlin | HP: 80
Robot X-99 | HP: 150

=== BATTLE ===

Fight: Warrior Thor vs Mage Merlin
Warrior Thor slashes Mage Merlin
Mage Merlin takes 25 damage. HP = 55
Mage Merlin casts spell on Warrior Thor
Warrior Thor takes 30 damage. HP = 90
Result:
Warrior Thor | HP: 90
Mage Merlin | HP: 55

Fight: Mage Merlin vs Robot X-99
Mage Merlin casts spell on Robot X-99
Robot X-99 takes 30 damage. HP = 120
Robot X-99 fires laser at Mage Merlin
Mage Merlin takes 20 damage. HP = 35
Result:
Mage Merlin | HP: 35
Robot X-99 | HP: 120

Fight: Robot X-99 vs Warrior Thor
Robot X-99 fires laser at Warrior Thor
Warrior Thor takes 20 damage. HP = 70
Warrior Thor slashes Robot X-99
Robot X-99 takes 25 damage. HP = 95
Result:
Robot X-99 | HP: 95
Warrior Thor | HP: 70

=== AFTER FIGHT ===
Warrior Thor | HP: 70
Mage Merlin | HP: 35
Robot X-99 | HP: 95
Mage Merlin heals +15 HP. HP = 50

=== TOURNAMENT ===

Fight: Warrior Thor vs Mage Merlin
Warrior Thor slashes Mage Merlin
Mage Merlin takes 25 damage. HP = 25
Mage Merlin casts spell on Warrior Thor
Warrior Thor takes 30 damage. HP = 40
Result:
Warrior Thor | HP: 40
Mage Merlin | HP: 25

Fight: Warrior Thor vs Robot X-99
Warrior Thor slashes Robot X-99
Robot X-99 takes 25 damage. HP = 70
Robot X-99 fires laser at Warrior Thor
Warrior Thor takes 20 damage. HP = 20
Result:
Warrior Thor | HP: 20
Robot X-99 | HP: 70

Fight: Mage Merlin vs Robot X-99
Mage Merlin casts spell on Robot X-99
Robot X-99 takes 30 damage. HP = 40
Robot X-99 fires laser at Mage Merlin
Mage Merlin takes 20 damage. HP = 5
Result:
Mage Merlin | HP: 5
Robot X-99 | HP: 40
Warrior Thor attacks weakest target: Mage Merlin
Warrior Thor slashes Mage Merlin
Mage Merlin takes 25 damage. HP = 0

=== BATTLE REPORT ===
Alive: 2
Dead: 1
Strongest: Robot X-99 | HP: 40
Weakest: Warrior Thor | HP: 20
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_364_BattleArena/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── BattleArenaApp.java
    │                 ├── game/
    │                 │   ├── Game.java
    │                 │   ├── BattleService.java
    │                 │   └── GameRunner.java
    │                 ├── characters/
    │                 │   ├── GameCharacter.java
    │                 │   ├── Warrior.java
    │                 │   ├── Mage.java
    │                 │   └── Robot.java
    │                 └── interfaces/
    │                     ├── Attackable.java
    │                     └── Healable.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.game.GameRunner;

public class BattleArenaApp {
    public static void main(String[] args) {
        GameRunner.run();
    }
}
```
```java
package com.yurii.pavlenko.interfaces;

import com.yurii.pavlenko.characters.GameCharacter;

public interface Attackable {
    void attack(GameCharacter target);
}
```
```java
package com.yurii.pavlenko.game;

import com.yurii.pavlenko.characters.*;

public class GameRunner {

    public static void run() {

        Warrior w = new Warrior("Warrior Thor");
        Mage m = new Mage("Mage Merlin");
        Robot r = new Robot("Robot X-99");

        Game game = new Game();

        game.add(w);
        game.add(m);
        game.add(r);

        System.out.println("=== START ===");
        game.showAll();

        System.out.println("\n=== BATTLE ===");

        BattleService.simulateFight(w, m);
        BattleService.simulateFight(m, r);
        BattleService.simulateFight(r, w);

        System.out.println("\n=== AFTER FIGHT ===");
        game.showAll();

        BattleService.healAllMages(game.getAll());
        BattleService.runTournament(game.getAll());
        BattleService.attackWeakest(game, w);
        BattleService.printBattleReport(game);
    }
}
```
```java
package com.yurii.pavlenko.characters;

import com.yurii.pavlenko.interfaces.Healable;

public class Mage extends GameCharacter implements Healable {

    public Mage(String name) {
        super(name, 80);
    }

    @Override
    public void attack(GameCharacter target) {
        int damage = 30;
        System.out.println(name + " casts spell on " + target.getName());
        target.takeDamage(damage);
    }

    @Override
    public void heal(int amount) {
        health += amount;
        System.out.println(name + " heals +" + amount + " HP. HP = " + health);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
