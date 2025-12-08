package othello;

import javafx.scene.paint.Color;

public class Constants {
    public static final int SQUARE_WIDTH = 80;
    public static final int WHITE = 0;
    public static final int BLACK = 1;
    public static final int CONTROLS_PANE_WIDTH = 250;
    public static final int SCENE_WIDTH = Constants.SQUARE_WIDTH * 10;
    public static final int SCENE_HEIGHT = Constants.SQUARE_WIDTH * 10; // get rid of one
    public static final int BOARD_WIDTH = Constants.SQUARE_WIDTH * Constants.NUM_BOARD_SQUARES;
    public static final int NUM_BOARD_SQUARES = 8;
    public static final Color BOARD_COLOR = Color.GREEN;
    public static final Color VALID_MOVE_COLOR = Color.web("#D3D3D3");
}
