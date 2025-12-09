package othello;

import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.util.ArrayList;


public class Referee {
    private Board board;
    private Pane boardPane;
    private Label scoreLabel;
    private Player whitePlayer;
    private Player blackPlayer;
    private Player currentPlayer;
    private int currentPlayerColor; //0 is white, 1 is black

    public Referee(Board board, Pane boardPane, Label scoreLabel) {
        this.board = board;
        this.boardPane = boardPane;
        this.scoreLabel = scoreLabel;
    }

    public void startGame() {
        this.currentPlayer = whitePlayer;
        this.currentPlayerColor = Constants.WHITE;
        board.showValidMoves(getCurrentColor(), Constants.VALID_MOVE_COLOR);
        this.currentPlayer.takeTurn(this.board, this);
    }

    public void setPlayers(Player whitePlayer, Player blackPlayer) {
        this.whitePlayer = whitePlayer;
        this.blackPlayer = blackPlayer;
        this.whitePlayer.setNextPlayer(blackPlayer);
        this.blackPlayer.setNextPlayer(whitePlayer);
    }

    public void nextTurn() {
        if (this.currentPlayerColor == Constants.BLACK) {
            this.currentPlayer = this.whitePlayer;
            this.currentPlayerColor = Constants.WHITE;
        } else {
            this.currentPlayer = this.blackPlayer;
            this.currentPlayerColor = Constants.BLACK;
        }

        board.showValidMoves(getCurrentColor(), Color.LIGHTGRAY);
        this.currentPlayer.takeTurn(this.board, this);
    }

    public void updateScore() {
        int blackScore = this.board.countScore(Color.BLACK);
        int whiteScore = this.board.countScore(Color.WHITE);
        this.scoreLabel.setText("Black Score: " + blackScore + "   White Score: " + whiteScore);
    }

    public void displayValidMoves() {
        board.showValidMoves(getCurrentColor(), Constants.VALID_MOVE_COLOR);
    }

    public Player getCurrentPlayer() {
        return this.currentPlayer;
    }

    public Pane getBoardPane() {
        return this.boardPane;
    }

    private Color getCurrentColor() {
        return (currentPlayerColor == Constants.BLACK) ? Color.BLACK : Color.WHITE;
    }
}
