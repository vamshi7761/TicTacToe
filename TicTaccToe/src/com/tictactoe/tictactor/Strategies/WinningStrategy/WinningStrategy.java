package com.tictactoe.tictactor.Strategies.WinningStrategy;

import com.tictactoe.tictactor.model.Board;
import com.tictactoe.tictactor.model.Move;

public interface WinningStrategy {

    boolean checkWinner(Move move, Board board);

    void handleUndo(Move move);

}
