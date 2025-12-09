package othello;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

/**
 * The BoardSquare class is a wrapper class for a Rectangle. The board is represented by an 8x8
 * array of BoardSquares. This class helps track if a piece is occupied...
 */
public class BoardSquare {
    private Rectangle rectangle;
    private Pieces piece;

    public BoardSquare(double x, double y, double size) {
        this.rectangle = new Rectangle(x, y, size, size);
        this.rectangle.setFill(Constants.BOARD_COLOR);
        this.rectangle.setStroke(Color.BLACK);
        this.piece = null; //each spot starts empty without piece
    }

    // returns rectangle so it can be used in the pane
    public Rectangle getRectangle() {
        return this.rectangle;
    }

    // returns the piece on a specific square if there is one
    public Pieces getPiece() {
        return this.piece;
    }

    public void placePiece(Pieces piece) {
        this.piece = piece;
    }

    public void removePiece(Pane boardpane) {
        if (this.piece != null) {
            boardpane.getChildren().remove(this.piece.getCircle());
            this.piece = null;
        }
    }
}
