package othello;

import javafx.scene.control.Label;
import javafx.scene.layout.Pane;

public class Game {
    private Player whitePlayer;
    private Player blackPlayer;
    private Player currentPlayer;
    private Board board;
    private Pane boardPane;
    private Referee referee;
    private Label scoreLabel;
    public Game(Board board, Pane boardPane, Label scoreLabel) {
        this.board = board;
        this.boardPane = boardPane;
        this.scoreLabel = scoreLabel;
        this.referee = new Referee(board, this.boardPane, scoreLabel);
    }

    public void startGame() {
        this.referee.startGame(this.whitePlayer, this.blackPlayer);
    }

    public void setPlayers(Player whitePlayer, Player blackPlayer) {
        this.whitePlayer = whitePlayer;
        this.blackPlayer = blackPlayer;
    }

    public Board getBoard() {
        return this.board;
    }

    public Referee getReferee() {
        return this.referee;
    }
}
