package othello;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import java.util.ArrayList;


public class Referee {
    private Board board;
    private Label scoreLabel;
    private Pane boardPane;
    private Player whitePlayer;
    private Player blackPlayer;
    private Player currentPlayer;
    private int currentPlayerColor; //0 is white, 1 is black
    private Timeline playTimeline;

    public Referee(Board board, Pane boardPane, Label scoreLabel) {
        this.board = board;
        this.boardPane = boardPane;
        this.scoreLabel = scoreLabel;
    }

    public void setPlayers(Player whitePlayer, Player blackPlayer) {
        this.whitePlayer = whitePlayer;
        this.blackPlayer = blackPlayer;
        this.whitePlayer.setNextPlayer(blackPlayer);
        this.blackPlayer.setNextPlayer(whitePlayer);
    }

    private void playTurn() {
        playTimeline.stop();
        board.showValidMoves(getCurrentColor(), Constants.VALID_MOVE_COLOR);
        currentPlayer.takeTurn(board, this);
    }

    private void toNextTurn() {
        board.showValidMoves(getCurrentColor(), Constants.VALID_MOVE_COLOR);
        currentPlayer.takeTurn(board, this);
    }

    private void nextPlayer() {
        if (this.currentPlayerColor == Constants.BLACK) {
            this.currentPlayer = this.whitePlayer;
            this.currentPlayerColor = Constants.WHITE;
        } else {
            this.currentPlayer = this.blackPlayer;
            this.currentPlayerColor = Constants.BLACK;
        }
    }

    public void startGame() {
        this.currentPlayer = whitePlayer;
        this.currentPlayerColor = Constants.WHITE;
        this.toNextTurn();
    }

    public void nextTurn() {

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

    private Color getCurrentColor() {
        return (currentPlayerColor == Constants.BLACK) ? Color.BLACK : Color.WHITE;
    }

    public Pane getBoardPane() {
        return this.boardPane;
    }

    public void moveOver() {
        updateScore();
        nextPlayer();
        new Timeline(new KeyFrame(Duration.millis(100), e -> toNextTurn())).play();
    }
}
