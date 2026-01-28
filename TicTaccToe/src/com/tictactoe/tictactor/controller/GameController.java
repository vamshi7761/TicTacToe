package com.tictactoe.tictactor.controller;
import com.tictactoe.tictactor.model.*;
import com.tictactoe.tictactor.enums.*;

import java.util.List;

public class GameController {

    public Game startGame(int size, List<Integer> players, List<Integer> winningStrategyTypes) throws Exception {
        return Game
                .getBuilder()
                .setPlayers(players)
                .setWinningStrategyTypes(winningStrategyTypes)
                .build();
    }

    public void displayBoard(Game game) {
        game.getBoard().display();
    }

    public GameState getGameStatus(Game game) {
        return game.getGameState();
    }

    public void makeMove(Game game) {
        game.makeMove();
    }

    public Player getWinner(Game game) {
        return game.getWinner();
    }

}
