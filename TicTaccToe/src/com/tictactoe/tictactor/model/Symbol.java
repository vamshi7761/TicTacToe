package com.tictactoe.tictactor.model;

public class Symbol {
    String symbol;
    String color;

    public Symbol(Character c) {
        this.symbol = c.toString();
    }

    public Symbol(String symbol)
    {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
