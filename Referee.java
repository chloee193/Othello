package othello;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.util.Duration;

/**
 * Enforces turn taking, scores, highlighting moves, game end, he's like managing the game
 */
public class Referee {
    private final Board board;
    private final Label scoreLabel;
    private final Label playerLabel;
    private final Pane boardPane;
    private Player whitePlayer;
    private Player blackPlayer;
    private Player currentPlayer;
    private Timeline playTimeline;

    /**
     * initializes referee that takes board, boardPane, and both labels
     * @param board game board
     * @param boardPane pane of the board
     * @param scoreLabel contains the score
     * @param playerLabel contains the player whose turn it is
     */
    public Referee(Board board, Pane boardPane, Label scoreLabel, Label playerLabel) {
        this.board = board;
        this.boardPane = boardPane;
        this.scoreLabel = scoreLabel;
        this.playerLabel = playerLabel;
    }

    /**
     * sets both players
     * @param whitePlayer plays white
     * @param blackPlayer plays black
     */
    public void setPlayers(Player whitePlayer, Player blackPlayer) {
        this.whitePlayer = whitePlayer;
        this.blackPlayer = blackPlayer;
        this.whitePlayer.setNextPlayer(blackPlayer);
        this.blackPlayer.setNextPlayer(whitePlayer);
    }

    /**
     * advances game to the next player's turn, manages the timeline and checks available moves
     */
    public void toNextTurn() {
        if (this.playTimeline != null) {
            this.playTimeline.stop();
            this.playTimeline = null;
        }
        this.updateForTurn();
        this.checkAvailableMoves();

        //erases any previous highlights, helpful for if the reset button is hit
        this.board.erasePossibleMoves();
        if (this.currentPlayer.isHumanPlayer()) {
            this.highlightPossibleMoves();
            this.currentPlayer.takeTurn(this.board, this);

        } else {
            // plays timeline only if player is a bot
            this.playTimeline = new Timeline(new KeyFrame(Duration.millis(Constants.TIMELINE_MILLIS), e -> {
                this.currentPlayer.takeTurn(this.board, this);
            }));
            this.playTimeline.setCycleCount(1);
            this.playTimeline.play();
        }
    }

   //goes to next player
    private void nextPlayer() {
        this.currentPlayer = this.currentPlayer.getNextPlayer();
    }

    //starts game/turn taking
    public void startGame() {
        this.currentPlayer = this.whitePlayer;
        this.toNextTurn();
    }

    //updates the score label every turn
    private void updateScore() {
        int blackScore = this.board.countScore(Color.BLACK);
        int whiteScore = this.board.countScore(Color.WHITE);
        this.scoreLabel.setText("White Score: " + whiteScore + "   Black Score: " + blackScore);
    }

    /**
     * The updatePlayerLabel method returns what the next player color is going to be, so it can be
     * displayed on the Player label
     */
    private void updatePlayerLabel() {
        //nextPlayerName is White when the color is black because this method is called in moveOver
        String nextPlayerName = (this.currentPlayer.getColor() == Constants.BLACK) ? "White" : "Black";
        this.playerLabel.setText("Currently: " + nextPlayerName + " Turn");
    }

    //gets color of a player
    private Color getCurrentColor() {
        return (this.currentPlayer.getColor() == Constants.BLACK) ? Color.BLACK : Color.WHITE;
    }

    //gets board pane
    public Pane getBoardPane() {
        return this.boardPane;
    }

    //when game ends (no more moves), stops timeline, determines + announces winner
    private void gameOver() {
        String gameWinner;
        if (this.playTimeline != null) { this.playTimeline.stop();}
        int finalWhiteScore = this.board.countScore(Color.WHITE);
        int finalBlackScore = this.board.countScore(Color.BLACK);
        if (finalWhiteScore > finalBlackScore) {
            gameWinner = "White Wins!";
        } else if (finalBlackScore > finalWhiteScore) {
            gameWinner = "Black Wins!";
        } else { gameWinner = "Tie!";}
        this.playerLabel.setText(gameWinner);
        this.board.erasePossibleMoves();
    }

    /**
     * finds the moves possible for current player
     * @param currentPlayerColor current player's color as a number 1 or 0
     * @return true if moves are possible
     */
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

    //highlights the moves that can happen for humans
    public void highlightPossibleMoves() {
        this.board.showValidMoves(this.getCurrentColor(), Constants.VALID_MOVE_COLOR);
    }

    /**
     * updateForTurn and checkAvailableMoves are helper methods for toNextTurn, which is called to
     * go to the next turn. It is for readability.
     */
    private void updateForTurn() {
        this.updateScore();
        this.updatePlayerLabel();
        this.nextPlayer();
    }

    //check if player has moves. if neither do, game over
    private void checkAvailableMoves() {
        if (!this.movesPossible(this.currentPlayer.getColor())) {
            this.nextPlayer();
            if (!this.movesPossible(this.currentPlayer.getColor())) {
                this.gameOver();
            }
        }
    }



}
