package com.tictactoe.tictactor.Strategies.WinningStrategy;

import com.tictactoe.tictactor.enums.WinningStrategyType;

public class WinningStrategyFactory {

    public static WinningStrategy getWinningStrategy (WinningStrategyType winningStrategyType)
    {
        switch (winningStrategyType)
        {
            case ROW_WINNING : return RowWinningStrategy.getInstance();

            case COLUMN_WINNING: return ColumnWinningStrategy.getInstance();

            case CORNER_WINNING: return CornerWinningStrategy.getInstance();

            case DIAGONAL_WINNING: return DiagonalWinningStrategy.getInstance();

        }
        return null;
    }
}
