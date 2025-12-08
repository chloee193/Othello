package othello;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class Board {
    private BoardSquare[][] boardSquares;
    private final Pane boardPane;
    public Board(Pane boardPane) {
        this.boardPane = boardPane;
        this.boardSquares = new BoardSquare[Constants.NUM_BOARD_SQUARES][Constants.NUM_BOARD_SQUARES];
        this.createBoardSquares();
        this.initialPieces();

        this.boardPane.setOnMouseClicked(event -> {
            int[] position = this.getSquareLocation(event.getX(), event.getY());
            if (position != null) {
                int row = position[0];
                int col = position[1];

                if (this.spotEmpty(row,col)) {
                    this.addPiece(row, col, Color.BLACK);
                }
            }
        });
    }

    private void createBoardSquares() {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                BoardSquare square = new BoardSquare(c * Constants.SQUARE_WIDTH,
                        r * Constants.SQUARE_WIDTH, Constants.SQUARE_WIDTH);
                this.boardSquares[r][c] = square;
                this.boardPane.getChildren().add(square.getRectangle());
            }
        }
    }

    public void addPiece(int row, int col, Color color) {
        Pieces piece = new Pieces(row, col, this.boardPane, color);
        this.boardSquares[row][col].placePiece(piece);
    }

    // creates the initial 4 pieces
    public void initialPieces() {
        this.addPiece(3,3, Color.WHITE);
        this.addPiece(4,4, Color.WHITE);
        this.addPiece(3,4, Color.BLACK);
        this.addPiece(4,3, Color.BLACK);
    }

    public BoardSquare getSquare(int row, int col) {
        return this.boardSquares[row][col];
    }

    public boolean spotEmpty(int row, int col) {
        return this.boardSquares[row][col].getPiece() == null;
    }

    public int[] getSquareLocation(double x, double y) {
        int col = (int)(x/Constants.SQUARE_WIDTH);
        int row = (int)(y/Constants.SQUARE_WIDTH);
        if (row < 0 || row >= Constants.NUM_BOARD_SQUARES || col < 0 ||
                col >= Constants.NUM_BOARD_SQUARES) {
            return null;
        }

        return new int[]{row, col};
    }

    public int countScore(Color color) {
        int score = 0;
        for (int r = 0; r < Constants.NUM_BOARD_SQUARES; r++) {
            for (int c = 0; c < Constants.NUM_BOARD_SQUARES; c++) {
                BoardSquare square = this.boardSquares[r][c];
                if (square.getPiece() != null && square.getPiece().getColor() == color) {
                    score++;
                }
            }
        }
        return score;
    }
}
