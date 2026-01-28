
package com.tictactoe.tictactor.command;

import com.tictactoe.tictactor.Dto.StartGameRequest;
import com.tictactoe.tictactor.Dto.StartGameResponse;
import com.tictactoe.tictactor.Repository.GameRepository;
import com.tictactoe.tictactor.enums.Command;
import com.tictactoe.tictactor.model.Game;
import com.tictactoe.tictactor.Util.InputUtil;

import java.util.*;
import java.util.UUID;

public class StartGameCommandHandler implements CommandHandler<StartGameRequest, StartGameResponse> {

    GameRepository gameRepository = new GameRepository();
    @Override
    public StartGameResponse executeCommand(StartGameRequest req) throws Exception {
        if (req == null || isIncomplete(req)) {
            req = gatherInteractively();
            if (req == null) {
                throw new IllegalStateException("Start game cancelled by user.");
            }
        }

        if (req.getPlayers().size() < 2) {
            throw new IllegalArgumentException("Need at least 2 players");
        }

        String gameId = UUID.randomUUID().toString();

       Game game = Game.getBuilder()
                .setPlayers(req.getPlayers())
                .setWinningStrategyTypes(req.getWinningStartegies())
                .build();
       gameRepository.save(game);
        System.out.println("Created Game with Id :"+game.getId());
        return new StartGameResponse(gameId,
                "Game created with players " + req.getPlayers() +
                        " and strategies " + req.getWinningStartegies());
    }

    @Override
    public String command() {
        return Command.STARTGAME.toString();
    }

    private boolean isIncomplete(StartGameRequest req) {
        return req.getPlayers() == null || req.getWinningStartegies() == null
                || req.getPlayers().size() < 2 || req.getWinningStartegies().isEmpty();
    }

    private StartGameRequest gatherInteractively() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Starting game setup. Type CANCEL to abort.");

        List<Integer> players = InputUtil.promptList(scanner,
                "Enter players (comma-separated integers): ", Integer::parseInt);
        if (players == null) return null;


        String STRATEGY_HINT =
                "Enter strategies (comma-separated integers):\n" +
                        "  1 - ROW_WINNING\n" +
                        "  2 - COLUMN_WINNING\n" +
                        "  3 - DIAGONAL_WINNING\n" +
                        "  4 - CORNER_WINNING\n" +
                        "Your input: ";

        List<Integer> strategies = InputUtil.promptList(scanner, STRATEGY_HINT, Integer::parseInt);

        if (strategies == null) return null;

        return new StartGameRequest(strategies, players);
    }
}
