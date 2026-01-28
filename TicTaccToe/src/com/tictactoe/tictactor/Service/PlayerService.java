package com.tictactoe.tictactor.Service;

import com.tictactoe.tictactor.Repository.PlayerRepository;
import com.tictactoe.tictactor.model.Player;

public class PlayerService {
    PlayerRepository playerRepository = new PlayerRepository();
    public Player createPlayer(Player player)
    {
        playerRepository.save(player);
        return player;
    }
}
