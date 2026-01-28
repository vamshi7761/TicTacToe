package com.tictactoe.tictactor.Strategies.BotPlaying;

import com.tictactoe.tictactor.enums.CellState;
import com.tictactoe.tictactor.model.*;

import java.util.List;

public class EasyBotPlayingStrategy implements  BotPlayingStrategy{
    @Override
    public Move makeMove(Board board, BotPlayer botPlayer) {
        Move move = null;
        for(List<Cell> rowList : board.getGrid())
        {
            for(Cell cell : rowList)
            {
                if(cell.getCellState().equals(CellState.EMPTY))
                {
                    move = new Move(new Cell(cell.getX(), cell.getY()),botPlayer);
                }
            }
        }
        return move;
    }
}
