package com.tictactoe.tictactor.Strategies.BotPlaying;

import com.tictactoe.tictactor.enums.BotDifficultyLevel;

public class BotPlayingStrategyFactory {
    public static BotPlayingStrategy getStrategy(BotDifficultyLevel level){
        if(level.equals(BotDifficultyLevel.EASY)){
            return new EasyBotPlayingStrategy();
        }
        else{
            throw new RuntimeException("Invalid Difficulty Level");
        }
    }
}
