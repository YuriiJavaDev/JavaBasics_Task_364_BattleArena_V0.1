###  🎮💾 Mini Project: Battle Arena

#### 💡 Idea

There are different characters:

- Warrior 🧑‍⚔️
- Mage 🧙
- Robot 🤖

All characters:

- have health
- can attack
- can take damage

Some can:

- heal
- have special abilities

![UML](UML_001.jpg)

---

💡 **Task №1**

Write a static method:

```java
simulateFight(GameCharacter a, GameCharacter b);
```

The method should:

1. Before the fight starts, check:
   if at least one character is dead (`isAlive() == false`)
   print:

```
Fight cancelled: dead fighter
```

and exit the method

1. If both characters are alive:
   print:

```
Fight: A vs B
```

then:

- the first character attacks the second
- if the second survived → he attacks the first
1. After the fight:
   print the state of both characters using `showInfo()`

Restrictions:

- the `GameCharacter`, `Warrior`, `Mage`, or `Robot` classes cannot be modified
- all code must be contained within Method

---

💡 **Task №2**

In `main`, write the method:

```java
healAllMages(List<GameCharacter> list)
```

The method should:

- loop through all characters
- if the character is a `Mage` → heal them for 15 HP

Restrictions:

- cannot modify existing classes
- use `instanceof`

---

💡 **Task №3**

In `main`, write the method:

```java
runTournament(List<GameCharacter> list)
```

The method should:

- organize free-for-all battles
- a character does not fight itself
- each battle is fought once
- if a character is already dead → they do not participate
- use the method `simulateFight`

---

💡 **Task №4**

Write a method:

```java
attackWeakest(Game game, GameCharacter attacker)
```

The method should:

1. Find among the characters:
- only living characters
- not including the attacker
- the character with the lowest HP
2. If no suitable characters are found:

```
No targets available
```

1. If found:

```
Attacker attacks weakest target
```

and perform the attack

---

💡 **Task №5**

Write a method:

```java
printBattleReport(Game game)
```

The method should print:

- the number of living characters
- the number of dead characters
- the strongest character (by HP among all)
- the weakest character (by HP among all) alive)

---

#### Example of console output:

```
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

#### Code example:

```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.game.GameRunner;

public class BattleArenaApp {
    public static void main(String[] args) {
        GameRunner.run();
    }
}
```
