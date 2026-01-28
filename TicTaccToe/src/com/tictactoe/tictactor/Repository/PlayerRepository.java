
package com.tictactoe.tictactor.Repository;

import com.tictactoe.tictactor.model.Player;

import java.util.HashMap;
import java.util.Map;

public class PlayerRepository {

    private static final Map<Integer, Player> playerMap = new HashMap<>();

    public void save( Player player) {
        playerMap.put(player.getId(), player);
    }

    public Player getPlayer(int id) {
        return playerMap.get(id);
    }
}
