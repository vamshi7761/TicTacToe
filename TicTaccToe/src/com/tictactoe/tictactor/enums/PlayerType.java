
package com.tictactoe.tictactor.enums;

public enum PlayerType {
    HUMAN(1),
    BOT(2);

    private final int code;

    PlayerType(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }


    public static PlayerType getPlayerTypeFromInput(int playerType) {


                switch (playerType) {
                    case 1:
                        return PlayerType.HUMAN;
                    case 2:
                        return PlayerType.BOT;
                    default:
                        System.err.println("Invalid choice. Please enter 1 or 2.");
                        return null;
                }

    }

}
