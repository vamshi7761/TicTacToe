package com.tictactoe.tictactor.model;

import com.tictactoe.tictactor.enums.CellState;

public class Cell {

    int x;
    int y;
    Symbol symbol;
    CellState cellState;

    public Cell(int r, int c) {
        this.x = r;
        this.y = c;
        this.cellState = CellState.EMPTY;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }

    public CellState getCellState() {
        return cellState;
    }

    public void setCellState(CellState cellState) {
        this.cellState = cellState;
    }

    public void display(){
        if(cellState.equals(CellState.EMPTY)){
            System.out.print("| - |");
        }else{
            System.out.print("| " + symbol.getSymbol() + " |");
        }
    }
}
