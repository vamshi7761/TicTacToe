
package com.tictactoe.tictactor;

import com.tictactoe.tictactor.Util.InputUtil;
import com.tictactoe.tictactor.command.CommandHandler;
import com.tictactoe.tictactor.command.CommandHandlerFactory;
import com.tictactoe.tictactor.enums.Command;

import java.util.Scanner;

public class MainApplication {
    public static void main(String[] args) throws Exception {
        CommandHandlerFactory commandHandlerFactory = new CommandHandlerFactory();
        commandHandlerFactory.init();

        displayMenu();
        while(true)
        {
            Scanner scanner = new Scanner(System.in);
            int commandCode = InputUtil.promptInt(scanner,"Give command number to execute : ");
            Command command = Command.fromCode(commandCode);
            CommandHandler commandHandler = CommandHandlerFactory.findCommandHandler(command);
            commandHandler.executeCommand(null);
        }

    }


    private static void displayMenu() {
        System.out.println("Choose a command by entering its number:");
        System.out.println("1 - STARTGAME");
        System.out.println("2 - QUIT");
        System.out.println("3 - CREATE_PLAYER");
        System.out.println("4 - START_PLAYING_GAME");
        System.out.println("5 - UNDO_LAST_MOVE");
        System.out.println("6 - DISPLAY_GAME_BOARD");
        System.out.println("Type CANCEL to abort.");
    }

}
