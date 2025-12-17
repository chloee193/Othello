package othello;

import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

/**
 * The Pane Organizer makes the visual ui/layout of the game. the board, border, controls, labels,
 * pieces all have to be placed on panes so be seen by the player.
 */
public class PaneOrganizer {
    private final Pane root;

    /**
     * creates the game's root, borderpane, board, labels, game and sets up the game. initializes
     * all those components
     */
    public PaneOrganizer() {
        this.root = new Pane();
        this.root.setPrefSize(Constants.SCENE_WIDTH + Constants.CONTROLS_PANE_WIDTH, Constants.SCENE_WIDTH);

        Pane borderPane = new Pane();
        borderPane.setPrefSize(Constants.SCENE_WIDTH + Constants.CONTROLS_PANE_WIDTH, Constants.SCENE_WIDTH);
        this.makeBorder(borderPane);

        Pane boardPane = new Pane();
        boardPane.setPrefSize(Constants.BOARD_WIDTH, Constants.BOARD_WIDTH);
        boardPane.setLayoutX(Constants.SQUARE_WIDTH);
        boardPane.setLayoutY(Constants.SQUARE_WIDTH);
        borderPane.getChildren().add(boardPane);

        // makes score label and player label
        Label scoreLabel = new Label("Black Score: 2   White Score: 2");
        scoreLabel.setLayoutX(Constants.SQUARE_WIDTH * 10.5);
        scoreLabel.setLayoutY(Constants.SQUARE_WIDTH * 5);
        Label playerLabel = new Label("Currently: White Turn");
        playerLabel.setLayoutX(Constants.SQUARE_WIDTH * 10.5);
        playerLabel.setLayoutY(Constants.SQUARE_WIDTH * 6);
        borderPane.getChildren().addAll(scoreLabel, playerLabel);

        //board and game
        Board board = new Board(boardPane);
        Game game = new Game(board, boardPane, scoreLabel, playerLabel);

        //setup
        SetupGame setupGame = new SetupGame(game);
        setupGame.startGame(new HumanPlayer(Constants.WHITE), new HumanPlayer(Constants.BLACK));
        Controls controls = new Controls(setupGame);
        Pane controlsPane = controls.getPane();
        controlsPane.setLayoutX(Constants.SQUARE_WIDTH * 10);
        controlsPane.setLayoutY(0);

        borderPane.getChildren().add(controlsPane);
        this.root.getChildren().add(borderPane);
    }

    /**
     * makes the border (separate from the board) becuase it has no functionalities, so it makes
     * more sense to separate it from the board + easier to count
     * @param borderPane makes the border
     */
    private void makeBorder(Pane borderPane) {
        for (int r = 0; r < 10; r ++) {
            for (int c = 0; c < 10; c++) {
                if (r == 0 || r == 9 || c == 0 || c == 9) {
                    Rectangle borderSquare = new Rectangle(Constants.SQUARE_WIDTH, Constants.SQUARE_WIDTH);
                    borderSquare.setFill(Constants.BORDER_COLOR);
                    borderSquare.setX(c * Constants.SQUARE_WIDTH);
                    borderSquare.setY(r * Constants.SQUARE_WIDTH);
                    borderSquare.setStroke(Color.BLACK);
                    borderPane.getChildren().add(borderSquare);
                }
            }
        }
    }

    //returns root pane
    public Pane getRoot() {return this.root;}
}