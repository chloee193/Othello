package othello;

import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class PaneOrganizer {
    private final Pane root;
    private final Pane boardPane;
    private final Pane borderPane;
    private final Controls controls;
    public PaneOrganizer() {
        this.root = new Pane();
        this.root.setPrefSize(Constants.SCENE_WIDTH + Constants.CONTROLS_PANE_WIDTH, Constants.SCENE_HEIGHT);

        this.boardPane = new Pane();
        this.boardPane.setPrefSize(Constants.BOARD_WIDTH, Constants.BOARD_WIDTH);

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Rectangle square = new Rectangle(Constants.SQUARE_WIDTH, Constants.SQUARE_WIDTH);
                square.setFill(Color.GREEN);
                square.setX(c * Constants.SQUARE_WIDTH);
                square.setY(r * Constants.SQUARE_WIDTH);
                square.setStroke(Color.BLACK);
                boardPane.getChildren().add(square);

            }
        }

        this.borderPane = new Pane();
        this.borderPane.setPrefSize(Constants.SCENE_WIDTH + Constants.CONTROLS_PANE_WIDTH, Constants.SCENE_HEIGHT);

        for (int r = 0; r < 10; r ++) {
            for (int c = 0; c < 10; c++) {
                if (r == 0 || r == 9 || c == 0 || c == 9) {
                    Rectangle borderSquare = new Rectangle(Constants.SQUARE_WIDTH, Constants.SQUARE_WIDTH);
                    borderSquare.setFill(Color.RED);
                    borderSquare.setX(c * Constants.SQUARE_WIDTH);
                    borderSquare.setY(r * Constants.SQUARE_WIDTH);
                    borderSquare.setStroke(Color.BLACK);
                    borderPane.getChildren().add(borderSquare);
                }
            }
        }


        this.boardPane.setLayoutX(Constants.SQUARE_WIDTH);
        this.boardPane.setLayoutY(Constants.SQUARE_WIDTH);
        borderPane.getChildren().add(boardPane);

        this.controls = new Controls(new SetupGame());
        Pane controlsPane = controls.getPane();
        controlsPane.setLayoutX(Constants.SQUARE_WIDTH * 10);
        controlsPane.setLayoutY(0);
        borderPane.getChildren().add(controlsPane);

        Board board = new Board(8, 8, boardPane);
    }

    public Pane getRoot() {return borderPane;}
}