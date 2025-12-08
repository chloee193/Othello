package othello;

import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;

public class HumanPlayer implements Player {
    private Player nextPlayer;
    private int color;

    public HumanPlayer(int color) {
        this.color = color;
    }

    @Override
    public void takeTurn(Board board, Referee referee) {
        referee.getBoardPane().setOnMouseClicked((MouseEvent e) -> {
            int[] pos = board.getSquareLocation(e.getX(), e.getY());


            if (pos != null) {
                boolean piecePlaced = referee.placePiece(pos[0], pos[1]);
                //removes the mouse clicked sensor so the human players can only move on their turn (figure out later)
                //if (piecePlaced) {
                    //referee.getBoardPane().setOnMouseClicked(null);
                }
            //}
        });
    }

    @Override
    public int getColor() {
        return this.color;
    }
    @Override
    public void setNextPlayer(Player nextPlayer) {
        this.nextPlayer = nextPlayer;
    }
    @Override
    public Player getNextPlayer() {
        return this.nextPlayer;
    }
}
