package othello;

import javafx.scene.control.Label;
import javafx.scene.layout.Pane;

public class Game {
    private Player whitePlayer;
    private Player blackPlayer;
    private Board board;
    private Referee referee;
    private Label playerLabel;
    public Game(Board board, Pane boardPane, Label scoreLabel, Label playerLabel) {
        this.board = board;
        this.playerLabel = new Label("Currently: White Turn");

        this.referee = new Referee(board, boardPane, scoreLabel, playerLabel);
    }

    public void startGame() {
        this.board.initialPieces();
        this.referee.startGame();
    }

    /**
     * setPlayers sets the game's white player and black player, and then gives it to the referee
     * @param whitePlayer
     * @param blackPlayer
     */
    public void setPlayers(Player whitePlayer, Player blackPlayer) {
        this.referee.setPlayers(whitePlayer, blackPlayer);
    }

    public Board getBoard() {
        return this.board;
    }
}
