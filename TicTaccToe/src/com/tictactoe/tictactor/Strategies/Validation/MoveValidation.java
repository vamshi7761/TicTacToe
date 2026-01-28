package com.tictactoe.tictactor.Strategies.Validation;

import com.tictactoe.tictactor.model.Board;
import com.tictactoe.tictactor.model.Cell;
import com.tictactoe.tictactor.model.Move;
import com.tictactoe.tictactor.model.Player;

public class MoveValidation {

    public static boolean validateMove(Move move, Board board)
    {
        Cell cell = move.getCell();
        int size = board.getSize();
        int row = cell.getX();
        int col = cell.getY();
        if(row < 0 || row >= size || col < 0 || col >= size)
        {
            return false;
        }
        if(board.getGrid().get(cell.getX()).get(cell.getY()).getCellState() != cell.getCellState())
        {
            return false;
        }

        return true;
    }
}
