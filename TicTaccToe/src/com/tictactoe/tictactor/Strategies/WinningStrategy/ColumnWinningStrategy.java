
package com.tictactoe.tictactor.Strategies.WinningStrategy;

import com.tictactoe.tictactor.model.Board;
import com.tictactoe.tictactor.model.Move;

import java.util.HashMap;
import java.util.Map;

public class ColumnWinningStrategy implements WinningStrategy {

    // column -> (symbol -> count)
    private final Map<Integer, Map<String, Integer>> colMap = new HashMap<>();

    // Singleton holder
    private static class Singleton {
        private static final WinningStrategy INSTANCE = new ColumnWinningStrategy();
    }

    public static WinningStrategy getInstance() {
        return Singleton.INSTANCE;
    }

    @Override
    public boolean checkWinner(Move move, Board board) {
        // Column index of the moved cell
        int col = move.getCell().getY();

        // Assuming player's symbol is represented as a String
        String symbol = move.getPlayer().getSymbol().getSymbol();
        // If your Symbol#getSymbol() returns a char, use:
        // String symbol = String.valueOf(move.getPlayer().getSymbol().getSymbol());

        // Initialize maps if absent
        colMap.putIfAbsent(col, new HashMap<>());
        Map<String, Integer> countMap = colMap.get(col);

        // Increment count for this symbol in this column
        int newCount = countMap.getOrDefault(symbol, 0) + 1;
        countMap.put(symbol, newCount);

        // Winner if the count equals the board size
        return newCount == board.getSize();
    }

    @Override
    public void handleUndo(Move move) {
        int col = move.getCell().getY();
        String symbol = move.getPlayer().getSymbol().getSymbol();
        // If Symbol#getSymbol() returns char:
        // String symbol = String.valueOf(move.getPlayer().getSymbol().getSymbol());

        Map<String, Integer> countMap = colMap.get(col);
        if (countMap == null) return;

        Integer count = countMap.get(symbol);
        if (count == null || count <= 0) return;

        int updated = count - 1;
        if (updated == 0) {
            countMap.remove(symbol);
        } else {
            countMap.put(symbol, updated);
        }

        // Clean up empty column entries
        if (countMap.isEmpty()) {
            colMap.remove(col);
        }
    }
}
