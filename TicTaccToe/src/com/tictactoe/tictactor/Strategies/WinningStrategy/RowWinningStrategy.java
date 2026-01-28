
package com.tictactoe.tictactor.Strategies.WinningStrategy;

import com.tictactoe.tictactor.model.Board;
import com.tictactoe.tictactor.model.Move;

import java.util.HashMap;
import java.util.Map;

public class RowWinningStrategy implements WinningStrategy {

    // row -> (symbol -> count)
    private final Map<Integer, Map<String, Integer>> rowMap = new HashMap<>();

    // Singleton holder
    private static class Singleton {
        private static final WinningStrategy INSTANCE = new RowWinningStrategy();
    }

    public static WinningStrategy getInstance() {
        return Singleton.INSTANCE;
    }

    @Override
    public boolean checkWinner(Move move, Board board) {
        // Row index of the moved cell
        int row = move.getCell().getX();

        // Assuming player's symbol is represented as a String
        String symbol = move.getPlayer().getSymbol().getSymbol();

        // Initialize maps if absent
        rowMap.putIfAbsent(row, new HashMap<>());
        Map<String, Integer> countMap = rowMap.get(row);

        // Increment count for this symbol on this row
        int newCount = countMap.getOrDefault(symbol, 0) + 1;
        countMap.put(symbol, newCount);

        // Winner if the count equals the board size
        return newCount == board.getSize();
    }

    @Override
    public void handleUndo(Move move) {
        int row = move.getCell().getX();
        String symbol = move.getPlayer().getSymbol().getSymbol();

        Map<String, Integer> countMap = rowMap.get(row);
        if (countMap == null) {
            return; // nothing to undo
        }

        Integer count = countMap.get(symbol);
        if (count == null || count <= 0) {
            return; // nothing to undo for this symbol
        }

        int updated = count - 1;
        if (updated == 0) {
            countMap.remove(symbol);
        } else {
            countMap.put(symbol, updated);
        }

        // Clean up empty row entries
        if (countMap.isEmpty()) {
            rowMap.remove(row);
        }
    }
}

