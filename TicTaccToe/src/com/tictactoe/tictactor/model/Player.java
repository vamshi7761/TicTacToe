package com.tictactoe.tictactor.model;

import com.tictactoe.tictactor.enums.PlayerType;

import java.util.UUID;

public abstract class Player {
    String name;
    int id;
    Symbol symbol;
    PlayerType playerType;
    private static int  counter= 1;

    public Player(String name, Symbol sym, PlayerType playerType) {
        this.name = name;
        this.symbol = sym;
        this.playerType = playerType;
        this.id = counter;
        counter += 1;
    }
    public abstract Move makeMove(Board board);
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }

    public PlayerType getPlayerType() {
        return playerType;
    }

    public void setPlayerType(PlayerType playerType) {
        this.playerType = playerType;
    }
}
