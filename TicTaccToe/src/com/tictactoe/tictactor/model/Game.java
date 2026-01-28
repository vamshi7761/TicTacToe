package com.tictactoe.tictactor.model;

import com.tictactoe.tictactor.Repository.GameRepository;
import com.tictactoe.tictactor.Repository.PlayerRepository;
import com.tictactoe.tictactor.Strategies.WinningStrategy.WinningStrategy;
import com.tictactoe.tictactor.Strategies.WinningStrategy.WinningStrategyFactory;
import com.tictactoe.tictactor.enums.CellState;
import com.tictactoe.tictactor.enums.GameState;
import com.tictactoe.tictactor.enums.WinningStrategyType;

import java.util.ArrayList;
import java.util.List;

public class Game {

    private Integer id;
    private Board board;
    private List<Integer> players;
    private List<Move> moveHistory;
    private Player winner;
    private GameState gameState;
    private int nextPlayerIndex;
    private List<Integer> winningStrategyTypes;
    PlayerRepository playerRepository = new PlayerRepository();
    GameRepository gameRepository = new GameRepository();
    private Integer counter = 1;

    public Game(Builder builder) throws Exception {
        if(builder.getPlayers().size() <2)
        {
            throw new Exception("Atleast 2 players are required");
        }
        this.board = new Board(builder.getPlayers().size()+1);
        this.players = builder.getPlayers();
        this.winningStrategyTypes = builder.getWinningStrategyTypes();
        this.gameState =GameState.INPROGRESS;
        this.nextPlayerIndex = 0;
        moveHistory= new ArrayList<>();
        this.id = counter;
        counter =+ 1;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void makeMove()
    {
        if(!this.gameState.equals(GameState.INPROGRESS))
        {
            System.out.println("Game Already Completed");
            return;
        }
        int boardSize = players.size();
        // Fetch the current player
        Player currPlayer = playerRepository.getPlayer(players.get(nextPlayerIndex));
        // Ask the player to make a move
        Move move = currPlayer.makeMove(board);
        move.setBoardSize(boardSize);
        // Update the board with the move received from player
        Cell cell = move.getCell();
        board.getGrid().get(cell.getX()).get(cell.getY()).setCellState(CellState.FILLED);
        board.getGrid().get(cell.getX()).get(cell.getY()).setSymbol(currPlayer.getSymbol());

        // Roll to the next user
        nextPlayerIndex ++;
        nextPlayerIndex %= boardSize; // 0,1,2,0,1,2,0

        // Update the moveHistory
        moveHistory.add(move);

        for(Integer winningStrategyType : winningStrategyTypes)
        {
            WinningStrategy winningStrategy = WinningStrategyFactory.
                getWinningStrategy(WinningStrategyType.fromValue(winningStrategyType));
            if(winningStrategy.checkWinner(move,board))
            {
                this.setGameState(GameState.WIN);
                this.setWinner(currPlayer);
                System.out.printf("Winner of the Game where Game id is: %d, %s%n", this.id, currPlayer.getName());
                return;
            }
        }

        // Check draw condition and update to DRAW
        if(moveHistory.size() == (board.getSize()*board.getSize())){
            this.setGameState(GameState.DRAW);
            System.out.println("Game Draw");
            return;
        }
        gameRepository.save(this);
    }

    public void undo() {
        // Remove and Get the last move from move History

        Move lastMove = moveHistory.get(moveHistory.size() - 1); // Get last element
        moveHistory.remove(moveHistory.size() - 1);

        // Update the board -> remove the move from the board
        Cell cell = lastMove.getCell();
        board.getGrid().get(cell.getX()).get(cell.getY()).setCellState(CellState.EMPTY);
        board.getGrid().get(cell.getY()).get(cell.getX()).setSymbol(null);
        // Update the status
        setGameState(GameState.INPROGRESS);
        setWinner(null);

        // playerIndex update
        nextPlayerIndex --;
        nextPlayerIndex %= board.getSize();

        for(Integer winningStrategyType : winningStrategyTypes)
        {
            WinningStrategy winningStrategy = WinningStrategyFactory.
                    getWinningStrategy(WinningStrategyType.fromValue(winningStrategyType));
            winningStrategy.handleUndo(lastMove);
        }
        gameRepository.save(this);
    }



    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public List<Integer> getPlayerList() {
        return players;
    }

    public void setPlayerList(List<Integer> playerList) {
        this.players = playerList;
    }

    public List<Move> getMoves() {
        return moveHistory;
    }

    public void setMoves(List<Move> moves) {
        this.moveHistory = moves;
    }

    public Player getWinner() {
        return winner;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }

    public GameState getGameState() {
        return gameState;
    }

    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }

    public int getNextPlayerIndex() {
        return nextPlayerIndex;
    }

    public void setNextPlayerIndex(int nextPlayerIndex) {
        this.nextPlayerIndex = nextPlayerIndex;
    }

    public static Builder getBuilder(){
        return new Builder();
    }

    public List<Integer> getWinningStrategyTypes() {
        return winningStrategyTypes;
    }

    public void setWinningStrategyTypes(List<Integer> winningStrategyTypes) {
        this.winningStrategyTypes = winningStrategyTypes;
    }

    public static class Builder{
        private List<Integer> players;
        private List<Integer> winningStrategyTypes;


        public List<Integer> getPlayers() {
            return players;
        }

        public Builder setPlayers(List<Integer> players) {
            this.players = players;
            return this;
        }

        public List<Integer> getWinningStrategyTypes() {
            return winningStrategyTypes;
        }

        public Builder setWinningStrategyTypes(List<Integer> winningStrategyTypes) {
            this.winningStrategyTypes = winningStrategyTypes;
            return this;
        }

        public Game build() throws Exception {
            return new Game(this);
        }
    }
}
