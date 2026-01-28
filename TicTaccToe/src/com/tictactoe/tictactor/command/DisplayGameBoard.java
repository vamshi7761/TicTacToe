package com.tictactoe.tictactor.command;

import com.tictactoe.tictactor.Repository.GameRepository;
import com.tictactoe.tictactor.Util.InputUtil;
import com.tictactoe.tictactor.enums.Command;
import com.tictactoe.tictactor.model.Game;

import java.util.Scanner;

public class DisplayGameBoard implements CommandHandler{

    GameRepository gameRepository = new GameRepository();

    @Override
    public String command() {
        return Command.UNDO_LAST_MOVE.toString();
    }

    @Override
    public Object executeCommand(Object o) throws Exception {
        Scanner scanner = new Scanner(System.in);

        Game game = null;

            Integer gameId = InputUtil.promptInt(scanner,"Give game Id to start :");
            game =  gameRepository.getGame(gameId);

        game.getBoard().display();

        return null;
    }

}
