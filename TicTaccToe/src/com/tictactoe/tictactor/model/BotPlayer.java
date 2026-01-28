package com.tictactoe.tictactor.model;


import com.tictactoe.tictactor.Strategies.BotPlaying.BotPlayingStrategy;
import com.tictactoe.tictactor.Strategies.BotPlaying.BotPlayingStrategyFactory;
import com.tictactoe.tictactor.enums.BotDifficultyLevel;
import com.tictactoe.tictactor.enums.PlayerType;

public class BotPlayer extends Player{

    private BotDifficultyLevel level;

    public BotPlayer(String name, String c, BotDifficultyLevel level) {
        super(name, new Symbol(c), PlayerType.BOT);
        this.level = level;
    }

    @Override
    public Move makeMove(Board board) {
        System.out.println("It's " + getName() + "'s turn.");
        // Based on the bot difficulty level we should get the bot playing strategy using simple factory
        BotPlayingStrategy strategy = BotPlayingStrategyFactory.getStrategy(level);
        // Get the Move from the strategy
        return strategy.makeMove(board, this);
    }

}