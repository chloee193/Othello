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
    public static final Color BORDER_COLOR = Color.web("#BB3F3F");
    public static final int[][] BOARD_WEIGHTS = {
            {200, -70, 30, 25, 25, 30, -70, 200},
            {-70, -100, -10, -10, -10, -10, -100, -70},
            {30, -10, 2, 2, 2, 2, -10, 30},
            {25, -10, 2, 2, 2, 2, -10, 25},
            {25, -10, 2, 2, 2, 2, -10, 25},
            {30, -10, 2, 2, 2, 2, -10, 30},
            {-70, -100, -10, -10, -10, -10, -100, -70},
            {200, -70, 30, 25, 25, 30, -70, 200}
    };

    public static final int HIGH_VALUE_MOVE = 10000;
    public static final int LOW_VALUE_MOVE = -10000;
}
