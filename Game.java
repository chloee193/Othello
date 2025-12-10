package othello;

import javafx.scene.control.Label;
import javafx.scene.layout.Pane;

/**
 * The game class controls some high level othello stuff. references the board and referee, starts
 * the game
 */
public class Game {
    private final Board board;
    private final Referee referee;

    /**
     * an instance of game that take a board, boardPane, scoreLabel, playerLabel
     * @param board the game board
     * @param boardPane the pane with the board on it
     * @param scoreLabel contains score
     * @param playerLabel contains who's turn it is
     */
    public Game(Board board, Pane boardPane, Label scoreLabel, Label playerLabel) {
        this.board = board;
        this.referee = new Referee(board, boardPane, scoreLabel, playerLabel);
    }

    //starts the game
    public void startGame() {
        this.board.initialPieces();
        this.referee.startGame();
    }

    /**
     * setPlayers sets the game's white player and black player, and then gives it to the referee
     * @param whitePlayer player w white pieces
     * @param blackPlayer player w black pieces
     */
    public void setPlayers(Player whitePlayer, Player blackPlayer) {
        this.referee.setPlayers(whitePlayer, blackPlayer);
    }

   //returns game board
    public Board getBoard() {
        return this.board;
    }
}
