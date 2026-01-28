
package com.tictactoe.tictactor.enums;

import java.util.Arrays;

public enum Command {
    STARTGAME(1),
    QUIT(2),
    CREATE_PLAYER(3),
    START_PLAYING_GAME(4),
    UNDO_LAST_MOVE(5),
    DISPLAY_GAME_BOARD(6);

    private final int code;

    Command(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    /** Find by numeric code */
    public static Command fromCode(int code) {

        switch (code) {
            case 1: return Command.STARTGAME;
            case 2: return Command.QUIT;
            case 3: return Command.CREATE_PLAYER;
            case 4: return Command.START_PLAYING_GAME;
            case 5: return Command.UNDO_LAST_MOVE;
            case 6: return Command.DISPLAY_GAME_BOARD;
            default:
                System.err.println("Invalid choice. Please enter a number between 1 and 6.");
                return null;
        }

    }

}
