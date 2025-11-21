package othello;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class Board {

    private int rows;
    private int cols;
    private final Pane boardPane;
    private final Pieces[][] grid;
    private boolean blackTurn = true;
    public Board(int rows, int cols, Pane boardPane) {
        this.rows = rows;
        this.cols = cols;
        this.boardPane = boardPane;
        this.grid = new Pieces[this.rows][this.cols];

        this.initialPieces();

        boardPane.setOnMouseClicked(event -> {
            int col = (int) (event.getX() / Constants.SQUARE_WIDTH);
            int row = (int) (event.getY() / Constants.SQUARE_WIDTH);

            if (row >= 0 && row < rows && col >= 0 && col < cols) {
                placePiece(row, col);
            }
        });
    }

    private void placePiece(int row, int col) {
        if (grid[row][col] == null) {
            Color color = blackTurn ? Color.BLACK : Color.WHITE;
            pieceLocation(row, col, color);
            blackTurn = !blackTurn;
        }
    }

    private void pieceLocation(int row, int col, Color color) {
        grid[row][col] = new Pieces(row, col, boardPane, color, true);
    }


    public Pieces getPiece(int row, int col) {
        return grid[row][col];
    }

    private void initialPieces() {
        this.grid[3][3] = new Pieces(3, 3, boardPane, Color.BLACK, true);
        this.grid[3][4] = new Pieces(3, 4, boardPane, Color.WHITE, true);
        this.grid[4][3] = new Pieces(4, 3, boardPane, Color.WHITE, true);
        this.grid[4][4] = new Pieces(4, 4, boardPane, Color.BLACK, true);
    }
}
