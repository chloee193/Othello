package othello;

import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Paint;

public class Pieces {
    private Circle circle;
    private int row;
    private int col;
    private boolean occupied;
    public Pieces(int row, int col, Pane boardPane, Color color, boolean occupied) {
        this.row = row;
        this.col = col;
        this.occupied = false;
        this.circle = new Circle(Constants.SQUARE_WIDTH/2 - 5);
        this.circle.setFill(color);
        this.circle.setCenterX(this.col*Constants.SQUARE_WIDTH + Constants.SQUARE_WIDTH/2 );
        this.circle.setCenterY(this.row*Constants.SQUARE_WIDTH + Constants.SQUARE_WIDTH/2);
        boardPane.getChildren().add(this.circle);
    }

    public void setColor(Color color) {
        this.circle.setFill(color);
        this.occupied = true;
    }

    public boolean isOccupied() {
        return this.occupied;
    }

    //public void setPosition(int newRow, int newCol) {
        //this.col = newCol;
        //this.row = newRow;
        //this.circle.setCenterX(this.col*Constants.SQUARE_WIDTH - Constants.SQUARE_WIDTH/2 );
        //this.circle.setCenterY(this.row*Constants.SQUARE_WIDTH - Constants.SQUARE_WIDTH/2);
    //}
}
