
package com.tictactoe.tictactor.enums;

import java.util.Arrays;

public enum BotDifficultyLevel {
    EASY(1),
    MEDIUM(2),
    HARD(3);

    private final int code;

    BotDifficultyLevel(int code) { this.code = code; }

    public int getCode() { return code; }

    public static BotDifficultyLevel fromCode(int code) {

        switch (code) {
            case 1: return BotDifficultyLevel.EASY;
            case 2: return BotDifficultyLevel.MEDIUM;
            case 3: return BotDifficultyLevel.HARD;
            default:
                System.err.println("Invalid choice. Please enter 1, 2, or 3.");
                return null;
        }
    }
}

