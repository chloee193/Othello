package othello;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

/**
 * The BoardSquare class is a wrapper class for a Rectangle. The board is represented by a 8x8
 * array of BoardSquares. Boardsquare represents a "smart rectangle/square", which is easier to use
 * to build to board and use the pieces for, because then you can contain them and they have certain
 * traits already.
 */
public class BoardSquare {
    private final Rectangle rectangle;
    private Piece piece;

    /**
     * Constructs a boardsquare by taking the x and y coordinates and the size. its colored black
     * after but the spot doesn't have a piece yet
     * @param x of the square
     * @param y of the square
     * @param size of the square
     */
    public BoardSquare(double x, double y, double size) {
        this.rectangle = new Rectangle(x, y, size, size);
        this.rectangle.setFill(Constants.BOARD_COLOR);
        this.rectangle.setStroke(Color.BLACK);
        this.piece = null; //each spot starts empty without piece
    }


    /**
     * Methods means to help encamsulate boardsquare so it's not exposed.
     */
    // returns rectangle so it can be used in the pane
    public Rectangle getRectangle() {
        return this.rectangle;
    }

    //returns true if there's a piece
    public boolean hasPiece() { return this.piece != null;}
    //returns the piece color of a piece
    public Color getPieceColor() { return (this.piece != null) ? this.piece.getColor() : null;}
    //sets the piece color
    public void setPieceColor(Color color) {if (this.piece != null) this.piece.setColor(color);}
    //places a piece
    public void placePiece(Piece piece) {
        this.piece = piece;
    }
    //removes piece from pane
    public void removePiece(Pane boardpane) {
        if (this.piece != null) {
            boardpane.getChildren().remove(this.piece.getCircle());
            this.piece = null;
        }
    }
}
