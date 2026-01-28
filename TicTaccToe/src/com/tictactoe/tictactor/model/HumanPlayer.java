package com.tictactoe.tictactor.model;

import com.tictactoe.tictactor.Strategies.Validation.MoveValidation;
import com.tictactoe.tictactor.enums.PlayerType;

import java.util.Scanner;

public class HumanPlayer extends Player{

    Scanner sc = new Scanner(System.in);
    public HumanPlayer(String name, String c) {
        super(name, new Symbol(c), PlayerType.HUMAN);
    }

    @Override
    public Move makeMove(Board board) {
        Move  move;
        do {
            System.out.println("It's " + getName() + "'s turn : Please enter the row and the column");
            int row = sc.nextInt();
            int column = sc.nextInt();
            move  = new Move(new Cell(row, column), this);
        }while(!MoveValidation.validateMove(move,board));
        return move;
    }
}
