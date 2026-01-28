
package com.tictactoe.tictactor.Strategies.WinningStrategy;

import com.tictactoe.tictactor.model.Board;
import com.tictactoe.tictactor.model.Move;
import com.tictactoe.tictactor.model.Symbol;

import java.util.Objects;

public class CornerWinningStrategy implements WinningStrategy {

    private static class SingleTon {
        private static final WinningStrategy INSTANCE = new CornerWinningStrategy();
    }

    public static WinningStrategy getInstance() {
        return CornerWinningStrategy.SingleTon.INSTANCE;
    }

    @Override
    public boolean checkWinner(Move move, Board board) {

        final Symbol symbol = move.getCell().getSymbol();

        final int last = board.getSize() - 1;
        // All four corners of an N x N board
        int[][] corners = {
                {0, 0},
                {0, last},
                {last, 0},
                {last, last}
        };

        for (int[] corner : corners) {
            int r = corner[0];
            int c = corner[1];

            Symbol cornerSymbol = board.getGrid().get(r).get(c).getSymbol();
            if (!Objects.equals(cornerSymbol, symbol)) {
                return false; // any corner mismatching breaks the "corner win"
            }
        }

        // All corners matched the move's symbol
        return true;
    }

    @Override
    public void handleUndo(Move move) {

    }


}
