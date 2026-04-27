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