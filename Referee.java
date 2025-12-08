package othello;

import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;



public class Referee {
    private Board board;
    private Player whitePlayer;
    private Player blackPlayer;
    private Player currentPlayer;
    private Label scoreLabel;
    private Pane boardPane;
    private int currentPlayerColor; //0 is white, 1 is black
    public Referee(Board board, Pane boardPane, Label scoreLabel) {
        this.board = board;
        this.boardPane = boardPane;
        this.scoreLabel = scoreLabel;
        this.currentPlayerColor = Constants.WHITE;
    }

    public void startGame(Player whitePlayer, Player blackPlayer) {
        //game.startGame();
        this.whitePlayer = whitePlayer;
        this.blackPlayer = blackPlayer;
        this.currentPlayer = whitePlayer;
        this.currentPlayerColor = Constants.WHITE;

        System.out.println("Started game");
        board.initialPieces();
        //updateScore();
        this.currentPlayer.takeTurn(this.board, this);
    }

    public boolean placePiece(int row, int col) {
        if (!this.board.spotEmpty(row, col)) return false;

        Color color = (this.currentPlayerColor == Constants.BLACK) ? Color.BLACK : Color.WHITE;
        this.board.addPiece(row, col, color);
        this.nextTurn();
        //this.updateScore();
        return true;
    }

    private void nextTurn() {
        if (this.currentPlayerColor == Constants.BLACK) {
            this.currentPlayerColor = Constants.WHITE;
            this.currentPlayer = this.whitePlayer;
        } else {
            this.currentPlayerColor = Constants.BLACK;
            this.currentPlayer = this.blackPlayer;
        }

        this.currentPlayer.takeTurn(this.board, this);
    }

    private void updateScore() {
        int blackScore = this.board.countScore(Color.BLACK);
        int whiteScore = this.board.countScore(Color.WHITE);
        this.scoreLabel.setText("Black Score: " + blackScore + "   White Score: " + whiteScore);
    }

    public Player getCurrentPlayer() {
        return this.currentPlayer;
    }

    public Pane getBoardPane() {
        return this.boardPane;
    }
}
