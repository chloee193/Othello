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
    public SetupGame(Board board, Pane boardPane, Label scoreLabel) {
        this.board = board;
        this.boardPane = boardPane;
        this.scoreLabel = scoreLabel;
        this.game = new Game(board, boardPane, this.scoreLabel);
    }

    public void startGame() {
        if (whitePlayer == null || blackPlayer == null) {
            System.out.println("players are null");
        } else {
            this.game.setPlayers(whitePlayer, blackPlayer);
            this.game.startGame();
        }
    }

    public void restartGame() {
        this.board.initialPieces();
        //other restart game stuff tbd
    }

    public void setPlayers(Player whitePlayer, Player blackPlayer) {
        this.whitePlayer = whitePlayer;
        this.blackPlayer = blackPlayer;
        this.whitePlayer.setNextPlayer(this.blackPlayer);
        this.blackPlayer.setNextPlayer(this.whitePlayer);
    }

    public Board getBoard() {
        return this.board;
    }
}
