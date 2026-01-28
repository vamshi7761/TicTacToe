
package com.tictactoe.tictactor.Strategies.WinningStrategy;

import com.tictactoe.tictactor.model.Board;
import com.tictactoe.tictactor.model.Move;

import java.util.HashMap;
import java.util.Map;

public class DiagonalWinningStrategy implements WinningStrategy {

    // main diagonal (x == y): symbol -> count
    private final Map<String, Integer> mainDiagCounts = new HashMap<>();

    // anti-diagonal (x + y == n - 1): symbol -> count
    private final Map<String, Integer> antiDiagCounts = new HashMap<>();

    // Singleton holder
    private static class Singleton {
        private static final WinningStrategy INSTANCE = new DiagonalWinningStrategy();
    }

    public static WinningStrategy getInstance() {
        return Singleton.INSTANCE;
    }

    @Override
    public boolean checkWinner(Move move, Board board) {
        int x = move.getCell().getX();
        int y = move.getCell().getY();
        int n = board.getSize();

        // Assuming player's symbol is represented as a String
        String symbol = move.getPlayer().getSymbol().getSymbol();
        // If Symbol#getSymbol() returns a char, use:
        // String symbol = String.valueOf(move.getPlayer().getSymbol().getSymbol());

        boolean onMainDiag = (x == y);
        boolean onAntiDiag = (x + y == n - 1);

        boolean won = false;

        if (onMainDiag) {
            int newCount = mainDiagCounts.getOrDefault(symbol, 0) + 1;
            mainDiagCounts.put(symbol, newCount);
            if (newCount == n) {
                won = true;
            }
        }

        if (onAntiDiag) {
            int newCount = antiDiagCounts.getOrDefault(symbol, 0) + 1;
            antiDiagCounts.put(symbol, newCount);
            if (newCount == n) {
                won = true;
            }
        }

        return won;
    }

    @Override
    public void handleUndo(Move move) {
        int x = move.getCell().getX();
        int y = move.getCell().getY();
        int n = move.getBoardSize();

        String symbol = move.getPlayer().getSymbol().getSymbol();

        boolean onMainDiag = (x == y);
        boolean onAntiDiag = (x + y == n - 1);

        if (onMainDiag) {
            Integer count = mainDiagCounts.get(symbol);
            if (count != null && count > 0) {
                int updated = count - 1;
                if (updated == 0) mainDiagCounts.remove(symbol);
                else mainDiagCounts.put(symbol, updated);
            }
        }

        if (onAntiDiag) {
            Integer count = antiDiagCounts.get(symbol);
            if (count != null && count > 0) {
                int updated = count - 1;
                if (updated == 0) antiDiagCounts.remove(symbol);
                else antiDiagCounts.put(symbol, updated);
            }
        }
    }
}
