package com.tictactoe.tictactor.Dto;

import com.tictactoe.tictactor.model.Player;

import java.util.List;

public class StartGameRequest {
    private List<Integer> winningStartegies;
    private List<Integer> players;

    public StartGameRequest(List<Integer> winningStartegies, List<Integer> players) {
        this.winningStartegies = winningStartegies;
        this.players = players;
    }

    public List<Integer> getWinningStartegies() {
        return winningStartegies;
    }

    public void setWinningStartegies(List<Integer> winningStartegies) {
        this.winningStartegies = winningStartegies;
    }

    public List<Integer> getPlayers() {
        return players;
    }

    public void setPlayerNames(List<Integer> playerNames) {
        this.players = players;
    }
}
