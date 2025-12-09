package othello;

import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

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
                boolean piecePlaced = board.placePiece(pos[0], pos[1], this.numToColor(this.color));
                if (piecePlaced) {
                    referee.getBoardPane().setOnMouseClicked(null);
                    referee.moveOver();
                }

            }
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

    @Override
    public boolean isHumanPlayer() {
        return true;
    }

    private Color numToColor(int color) {
        return (color == Constants.BLACK) ? Color.BLACK : Color.WHITE;
    }


}
