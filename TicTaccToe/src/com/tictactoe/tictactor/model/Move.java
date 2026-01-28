package com.tictactoe.tictactor.model;

public class Move {
    private Cell cell;
    private Player player;
    private Integer boardSize;

    public Move(Cell cell, Player player) {
        this.cell = cell;
        this.player = player;
    }

    public Integer getBoardSize() {
        return boardSize;
    }

    public void setBoardSize(Integer boardSize) {
        this.boardSize = boardSize;
    }

    public Cell getCell() {
        return cell;
    }

    public void setCell(Cell cell) {
        this.cell = cell;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }
}
