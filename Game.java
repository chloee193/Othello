package othello;

import javafx.scene.control.Label;
import javafx.scene.layout.Pane;

public class Game {
    private Player whitePlayer;
    private Player blackPlayer;
    private Board board;
    private Referee referee;
    public Game(Board board, Pane boardPane, Label scoreLabel) {
        this.board = board;
        this.referee = new Referee(board, boardPane, scoreLabel);
    }

    public void startGame() {
        board.initialPieces();
        referee.startGame();
    }

    public void setPlayers(Player whitePlayer, Player blackPlayer) {
        this.whitePlayer = whitePlayer;
        this.blackPlayer = blackPlayer;

        referee.setPlayers(whitePlayer, blackPlayer);
    }


}
