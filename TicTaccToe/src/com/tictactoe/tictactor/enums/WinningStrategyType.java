
package com.tictactoe.tictactor.enums;

public enum WinningStrategyType {

    ROW_WINNING(1),
    COLUMN_WINNING(2),
    DIAGONAL_WINNING(3),
    CORNER_WINNING(4);

    private final int value;

    WinningStrategyType(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    // Method to get enum by numeric value
    public static WinningStrategyType fromValue(int value) {
        for (WinningStrategyType type : WinningStrategyType.values()) {
            if (type.value == value) {
                return type;
            }
        }
        throw new IllegalArgumentException("Invalid value: " + value);
    }
}
