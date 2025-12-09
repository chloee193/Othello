package othello;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.util.Duration;

public class Referee {
    private Board board;
    private Label scoreLabel;
    private Label playerLabel;
    private Pane boardPane;
    private Player whitePlayer;
    private Player blackPlayer;
    private Player currentPlayer;
    private int currentPlayerColor; //0 is white, 1 is black
    private Timeline playTimeline;

    public Referee(Board board, Pane boardPane, Label scoreLabel, Label playerLabel) {
        this.board = board;
        this.boardPane = boardPane;
        this.scoreLabel = scoreLabel;
        this.playerLabel = playerLabel;
    }

    public void setPlayers(Player whitePlayer, Player blackPlayer) {
        this.whitePlayer = whitePlayer;
        this.blackPlayer = blackPlayer;
        this.whitePlayer.setNextPlayer(blackPlayer);
        this.blackPlayer.setNextPlayer(whitePlayer);
    }


    private void toNextTurn() {
        if (this.playTimeline != null) { this.playTimeline.stop();}
        this.board.erasePossibleMoves();
        if (this.currentPlayer.isHumanPlayer()) { this.highlightPossibleMoves();}
        this.currentPlayer.takeTurn(this.board, this);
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
        this.currentPlayer = this.whitePlayer;
        this.currentPlayerColor = Constants.WHITE;
        this.toNextTurn();
    }

    private void updateScore() {
        int blackScore = this.board.countScore(Color.BLACK);
        int whiteScore = this.board.countScore(Color.WHITE);
        this.scoreLabel.setText("Black Score: " + blackScore + "   White Score: " + whiteScore);
    }

    private void updatePlayerLabel() {
        String playerName = (currentPlayer.getColor() == Constants.BLACK) ? "Black" : "White";
        this.playerLabel.setText("Currently: " + playerName + " Turn");
    }

    private Color getCurrentColor() {
        return (this.currentPlayerColor == Constants.BLACK) ? Color.BLACK : Color.WHITE;
    }

    public Pane getBoardPane() {
        return this.boardPane;
    }

    public void moveOver() {
        this.updateScore();
        this.updatePlayerLabel();
        this.nextPlayer();

        if (!this.movesPossible(this.currentPlayerColor)) {
            this.nextPlayer();
            if (!this.movesPossible(this.currentPlayerColor)) {
                //gameOver();
                return;
            }
        }

        this.playTimeline = new Timeline(new KeyFrame(Duration.millis(250), e -> this.toNextTurn()));
        this.playTimeline.setCycleCount(1);
        this.playTimeline.play();
    }

    private boolean movesPossible(int currentPlayerColor) {
        for (int r = 0; r < Constants.NUM_BOARD_SQUARES; r++) {
            for (int c = 0; c < Constants.NUM_BOARD_SQUARES; c++) {
                if (this.board.checkValidMove(r, c, (currentPlayerColor == Constants.BLACK) ? Color.BLACK : Color.WHITE)) {
                    return true;
                }
            }
        }

        return false;
    }

    public void highlightPossibleMoves() {
        this.board.showValidMoves(this.getCurrentColor(), Constants.VALID_MOVE_COLOR);
    }
}
