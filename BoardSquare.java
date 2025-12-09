package othello;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

/**
 * The BoardSquare class is a wrapper class for a Rectangle. The board is represented by a 8x8
 * array of BoardSquares. This class helps track if a piece is occupied...
 */
public class BoardSquare {
    private final Rectangle rectangle;
    private Piece piece;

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

    public boolean hasPiece() { return this.piece != null;}
    public Color getPieceColor() { return (this.piece != null) ? this.piece.getColor() : null;}
    public void setPieceColor(Color color) {if (this.piece != null) this.piece.setColor(color);}
    public void setPiece(Piece piece) { this.piece = piece;}

    public void placePiece(Piece piece) {
        this.piece = piece;
    }

    public void removePiece(Pane boardpane) {
        if (this.piece != null) {
            boardpane.getChildren().remove(this.piece.getCircle());
            this.piece = null;
        }
    }
}
