package othello;

import javafx.scene.control.Label;
import javafx.scene.layout.Pane;

public class SetupGame {
    private Game game;
    private Board board;
    private Pane boardPane;
    private Player whitePlayer;
    private Player blackPlayer;
    private Label scoreLabel;
    private Referee referee;
    public SetupGame(Game game, Board board, Pane boardPane, Label scoreLabel) {
        this.game = game;
        this.board = board;
        this.boardPane = boardPane;
        this.scoreLabel = scoreLabel;
        this.referee = new Referee(board, boardPane, scoreLabel);
    }

    public void startGame() {
        if (referee != null) {
            referee.startGame();
        } else {
            System.out.println("ref isn't initialized, set the players and debug");
        }
    }

    public void setPlayers(Player whitePlayer, Player blackPlayer) {
        referee.stopGame();
        this.whitePlayer = whitePlayer;
        this.blackPlayer = blackPlayer;
        this.referee = new Referee(this.board, this.boardPane, this.scoreLabel);
        this.referee.setPlayers(whitePlayer, blackPlayer);
        this.game.setPlayers(whitePlayer, blackPlayer);
    }

    public Board getBoard() {
        return this.board;
    }

    public void resetGame() {
        board.resetBoard();
        referee.startGame();
        referee.updateScore();
    }
}
