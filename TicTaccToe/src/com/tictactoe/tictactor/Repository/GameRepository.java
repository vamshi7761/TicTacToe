package com.tictactoe.tictactor.Repository;

import com.tictactoe.tictactor.model.Game;
import com.tictactoe.tictactor.model.Player;

import java.util.HashMap;
import java.util.Map;

public class GameRepository {

    private static Map<Integer, Game> gameMap= new HashMap<>();

    public void save( Game game) {
        gameMap.put(game.getId(), game);
        System.out.println("debug");
    }

    public Game getGame(int id) {
        System.out.println("debug");
        return gameMap.get(id);
    }
}
