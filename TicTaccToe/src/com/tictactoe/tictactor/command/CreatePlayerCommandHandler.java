package com.tictactoe.tictactor.command;

import com.tictactoe.tictactor.Service.PlayerService;
import com.tictactoe.tictactor.Util.InputUtil;
import com.tictactoe.tictactor.enums.BotDifficultyLevel;
import com.tictactoe.tictactor.enums.Command;
import com.tictactoe.tictactor.enums.PlayerType;
import com.tictactoe.tictactor.model.*;

import java.util.Scanner;

public class CreatePlayerCommandHandler implements  CommandHandler{
    PlayerService playerService = new PlayerService();
    @Override
    public Player executeCommand(Object o) throws Exception {
        Scanner scanner = new Scanner(System.in);
        String name = InputUtil.promptString(scanner,"Enter name :");
        String symbolName = InputUtil.promptString(scanner,"Enter Symbol :");

        int playerTypeValue = InputUtil.promptInt(scanner,
                "Choose Player Type:\n1 - Human\n2 - Bot\nEnter your choice: ");

        PlayerType playerType = PlayerType.getPlayerTypeFromInput(playerTypeValue);
        Player player = null;
        if(playerType.equals(PlayerType.HUMAN))
        {
           player  = new HumanPlayer(name,symbolName);
        }
        else if(playerType.equals(PlayerType.BOT))
        {
            int botDifficultLevelValue = InputUtil.promptInt(scanner,"Enter Bot difficult level value, 1 : easy, 2 : medium, 3 : hard");
            BotDifficultyLevel botDifficultyLevel = BotDifficultyLevel.fromCode(botDifficultLevelValue);
            player = new BotPlayer(name,symbolName,botDifficultyLevel);
        }
        playerService.createPlayer(player);
        System.out.println("Created Player Id :"+player.getId());
        return player;
    }

    @Override
    public String command() {
        return Command.CREATE_PLAYER.toString();
    }
}
