package com.tictactoe.tictactor.command;

import com.tictactoe.tictactor.Strategies.WinningStrategy.WinningStrategy;
import com.tictactoe.tictactor.enums.Command;

import java.util.HashMap;
import java.util.Map;

public class CommandHandlerFactory {

    final static Map<String, CommandHandler> commandHandlerMap = new HashMap<>();

    public void init()
    {
        CommandHandler startGameCommandHandler = new StartGameCommandHandler();
        commandHandlerMap.put(Command.STARTGAME.toString(),startGameCommandHandler);

        CommandHandler quitApplication = new QuitApplicationCommandHandler();
        commandHandlerMap.put(Command.QUIT.toString(),quitApplication);

        CommandHandler createPlayer = new CreatePlayerCommandHandler();
        commandHandlerMap.put(Command.CREATE_PLAYER.toString(),createPlayer);

        CommandHandler startPlayingGameCommandHandler = new StartPlayingGameCommandHandler();
        commandHandlerMap.put(Command.START_PLAYING_GAME.toString(),startPlayingGameCommandHandler);

        CommandHandler undoLastMoveOfTheGame = new UndoLastMoveCommandHandler();
        commandHandlerMap.put(Command.UNDO_LAST_MOVE.toString(),undoLastMoveOfTheGame);

        CommandHandler displayGameBoard  = new DisplayGameBoard();
        commandHandlerMap.put(Command.DISPLAY_GAME_BOARD.toString(),displayGameBoard);


        System.out.println(commandHandlerMap);
    }

    public static CommandHandler findCommandHandler(Command command)
    {
        return commandHandlerMap.get(command.toString());
    }

}
