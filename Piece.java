package othello;

import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;
import javafx.scene.layout.Pane;

public class Piece {
    private final Circle circle;

    public Piece(int row, int col, Pane boardPane, Color color) {
        Circle circle = new Circle((float) Constants.SQUARE_WIDTH/2 -5);
        circle.setFill(color);
        circle.setCenterX((float)(col * Constants.SQUARE_WIDTH + Constants.SQUARE_WIDTH/2));
        circle.setCenterY((float)(row * Constants.SQUARE_WIDTH + Constants.SQUARE_WIDTH/2));
        boardPane.getChildren().add(circle);
        this.circle = circle;
    }

    public void setColor(Color color) {
        this.circle.setFill(color);
    }

    public Color getColor() {
        return (Color) this.circle.getFill();
    }

    public Circle getCircle() {
        return this.circle;
    }
}
