package com.tictactoe.tictactor.Dto;



public class StartGameResponse {
    private final String gameId;
    private final String message;

    public StartGameResponse(String gameId, String message) {
        this.gameId = gameId;
        this.message = message;
    }

    public String getGameId() { return gameId; }
    public String getMessage() { return message; }
}
