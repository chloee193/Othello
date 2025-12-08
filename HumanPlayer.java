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
    public void setNextPlayer(Player nextPlayer) {
        this.nextPlayer = nextPlayer;
    }

    @Override
    public void takeTurn(Board board, Referee referee) {
        referee.getBoardPane().setOnMouseClicked((MouseEvent e) -> {
            int[] pos = board.getSquareLocation(e.getX(), e.getY());
            if (pos != null) {
                referee.placePiece(pos[0], pos[1]);
            }
        });
    }

    @Override
    public int getColor() {
        return this.color;
    }

    @Override
    public Player getNextPlayer() {
        return this.nextPlayer;
    }
}
