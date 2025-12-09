package othello;

import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class PaneOrganizer {
    private final Pane root;
    private final Pane boardPane;
    private final Pane borderPane;
    private final Controls controls;
    private Board board;
    private Game game;
    private SetupGame setupGame;
    private Label scoreLabel;
    private Label playerLabel;
    public PaneOrganizer() {
        this.root = new Pane();
        this.root.setPrefSize(Constants.SCENE_WIDTH + Constants.CONTROLS_PANE_WIDTH, Constants.SCENE_HEIGHT);

        this.borderPane = new Pane();
        this.borderPane.setPrefSize(Constants.SCENE_WIDTH + Constants.CONTROLS_PANE_WIDTH, Constants.SCENE_HEIGHT);
        this.makeBorder();

        this.boardPane = new Pane();
        this.boardPane.setPrefSize(Constants.BOARD_WIDTH, Constants.BOARD_WIDTH);
        this.boardPane.setLayoutX(Constants.SQUARE_WIDTH);
        this.boardPane.setLayoutY(Constants.SQUARE_WIDTH);
        this.borderPane.getChildren().add(this.boardPane);

        // makes score label and player label
        this.scoreLabel = new Label("Black Score: 2   White Score: 2");
        this.scoreLabel.setLayoutX(Constants.SQUARE_WIDTH * 10.5);
        this.scoreLabel.setLayoutY(Constants.SQUARE_WIDTH * 5);
        this.playerLabel = new Label("Currently: White Turn");
        this.playerLabel.setLayoutX(Constants.SQUARE_WIDTH * 10.5);
        this.playerLabel.setLayoutY(Constants.SQUARE_WIDTH * 6);
        this.borderPane.getChildren().addAll(scoreLabel, playerLabel);

        this.board = new Board(this.boardPane);
        this.game = new Game(this.board, this.boardPane, this.scoreLabel, this.playerLabel);

        this.setupGame = new SetupGame(this.game);
        this.setupGame.startGame(new HumanPlayer(Constants.WHITE), new HumanPlayer(Constants.BLACK));
        this.controls = new Controls(this.setupGame);
        Pane controlsPane = this.controls.getPane();
        controlsPane.setLayoutX(Constants.SQUARE_WIDTH * 10);
        controlsPane.setLayoutY(0);

        this.borderPane.getChildren().add(controlsPane);
        this.root.getChildren().add(this.borderPane);
    }

    private void makeBorder() {
        for (int r = 0; r < 10; r ++) {
            for (int c = 0; c < 10; c++) {
                if (r == 0 || r == 9 || c == 0 || c == 9) {
                    Rectangle borderSquare = new Rectangle(Constants.SQUARE_WIDTH, Constants.SQUARE_WIDTH);
                    borderSquare.setFill(Constants.BORDER_COLOR);
                    borderSquare.setX(c * Constants.SQUARE_WIDTH);
                    borderSquare.setY(r * Constants.SQUARE_WIDTH);
                    borderSquare.setStroke(Color.BLACK);
                    this.borderPane.getChildren().add(borderSquare);
                }
            }
        }
    }

    public Label getScoreLabel() {
        return this.scoreLabel;
    }
    public Label getPlayerLabel() {return this.playerLabel;}

    public Pane getRoot() {return this.root;}
}