package com.tictactoe.tictactor.Strategies.BotPlaying;

import com.tictactoe.tictactor.model.Board;
import com.tictactoe.tictactor.model.BotPlayer;
import com.tictactoe.tictactor.model.Move;

public interface BotPlayingStrategy {

    public Move makeMove(Board board, BotPlayer botPlayer);
}
