package com.yurii.pavlenko.game;

import com.yurii.pavlenko.characters.GameCharacter;
import java.util.ArrayList;
import java.util.List;

public class Game {

    private List<GameCharacter> characters = new ArrayList<>();

    public void add(GameCharacter c) {
        characters.add(c);
    }

    public List<GameCharacter> getAll() {
        return new ArrayList<>(characters);
    }

    public void showAll() {
        for (GameCharacter c : characters) {
            c.showInfo();
        }
    }
}