package othello;

import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

/**
 * implements the human interface. in charge of all of the human player functions. handles things
 * like mouse clicking and places pieces.
 */
public class HumanPlayer implements Player {
    private Player nextPlayer;
    private final int color;

    /*makes a human player with a certain color
     */
    public HumanPlayer(int color) {
        this.color = color;
    }

    /**
     * called for a player to take their turn, gets the mouse clicked event working so you can click
     * the screen and place a piece down.
     * @param board game board
     * @param referee manages turn taking
     */
    @Override
    public void takeTurn(Board board, Referee referee) {
        referee.getBoardPane().setOnMouseClicked((MouseEvent e) -> {
            int[] pos = board.getSquareLocation(e.getX(), e.getY());

            if (pos != null) {
                boolean piecePlaced = board.placePiece(pos[0], pos[1], this.numToColor(this.color));
                if (piecePlaced) {
                    referee.getBoardPane().setOnMouseClicked(null);
                    referee.toNextTurn();
                }

            }
        });
    }

    /**
     * gets the color of a player
     * @return color
     */
    @Override
    public int getColor() {
        return this.color;
    }

    /**
     * switches to the next player
     * @param nextPlayer next person/thing playing
     */
    @Override
    public void setNextPlayer(Player nextPlayer) {
        this.nextPlayer = nextPlayer;
    }

    /**
     * gets the next player
     * @return the next player
     */
    @Override
    public Player getNextPlayer() {
        return this.nextPlayer;
    }

    /**
     * check if a player is a bot
     * @return true if they are human, false if bot
     */
    @Override
    public boolean isHumanPlayer() {
        return true;
    }

    /**
     * turns a player's numberColor (0 or 1) into a collor (white or black)
     * @return color black or white
     */
    private Color numToColor(int color) {
        return (color == Constants.BLACK) ? Color.BLACK : Color.WHITE;
    }
}
