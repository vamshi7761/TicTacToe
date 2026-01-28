package com.tictactoe.tictactor.command;


public interface CommandHandler<input, output> {
   public output executeCommand(input input) throws Exception;

   public String command();
}

