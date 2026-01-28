package com.tictactoe.tictactor.model;

import java.util.ArrayList;
import java.util.List;

public class Board {

    int size;
    List<List<Cell>> grid;

    public int getSize() {
        return size;
    }

    public Board(int size)
    {
        this.size = size;
        grid = new ArrayList<>(size);
        for(int i=0;i<size;i++)
        {
            List<Cell> rowList = new ArrayList<>();
            for(int j=0;j<size;j++)
            {
                rowList.add(new Cell(i,j));
            }
            grid.add(rowList);
        }
    }

    public void setSize(int size) {
        this.size = size;
    }

    public List<List<Cell>> getGrid() {
        return grid;
    }

    public void setGrid(List<List<Cell>> grid) {
        this.grid = grid;
    }

    public void display() {
        for(List<Cell> row : grid){
            for(Cell cell : row){
                cell.display();
            }
            System.out.println();
        }
    }
}
