package com.tictactoe.tictactor.command;

import com.tictactoe.tictactor.enums.Command;

public class QuitApplicationCommandHandler implements  CommandHandler{

    @Override
    public Object executeCommand(Object o) throws Exception {
        System.exit(0);
        return null;
    }

    @Override
    public String command() {
        return Command.QUIT.toString();
    }
}
