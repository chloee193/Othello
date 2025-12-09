package othello;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.util.ArrayList;

public class Board {
    private BoardSquare[][] boardSquares;
    private final Pane boardPane;
    public Board(Pane boardPane) {
        this.boardPane = boardPane;
        this.boardSquares = new BoardSquare[Constants.NUM_BOARD_SQUARES][Constants.NUM_BOARD_SQUARES];
        this.createBoardSquares();
        this.initialPieces();
    }

    private void createBoardSquares() {
        for (int r = 0; r < Constants.NUM_BOARD_SQUARES; r++) {
            for (int c = 0; c < Constants.NUM_BOARD_SQUARES; c++) {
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

    public boolean placePiece(int row, int col, Color color) {
        if (!this.checkValidMove(row, col, color)) return false;
        this.addPiece(row, col, color);
        this.flipPieces(row, col, color);
        return true;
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

    public boolean checkValidMove(int row, int col, Color color) {
        if (!this.spotEmpty(row, col)) return false;

        Color opponentColor = (color == Color.BLACK) ? Color.WHITE : Color.BLACK;
        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
        for (int[] direction : directions) {
            int r = row + direction[0];
            int c = col + direction[1];
            boolean opponentPiecesBetween = false;

            while (r >= 0 && r < Constants.NUM_BOARD_SQUARES && c >= 0 && c < Constants.NUM_BOARD_SQUARES) {
                if (this.getSquare(r, c).getPiece() == null) break;
                Color pieceColor = this.getSquare(r, c).getPiece().getColor();
                if (pieceColor == opponentColor) {
                    opponentPiecesBetween = true;
                } else if (this.getSquare(r, c).getPiece().getColor() == color) {
                    if (opponentPiecesBetween) return true;
                    else break;
                } else {
                    break; // check if this is necessary
                }
                r += direction[0];
                c += direction[1];
            }
        }
        return false;
    }

     private void flipPieces(int row, int col, Color color) {
        Color opponentColor = (color == Color.BLACK) ? Color.WHITE : Color.BLACK;
        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
        for (int[] direction : directions) {
            int r = row + direction[0];
            int c = col + direction[1];
            boolean opponentPiecesBetween = false;
            ArrayList<BoardSquare> piecesToBeFlipped = new ArrayList<>();

            while (r >= 0 && r < Constants.NUM_BOARD_SQUARES && c >= 0 && c < Constants.NUM_BOARD_SQUARES) {
                BoardSquare square = this.getSquare(r, c);
                if (square.getPiece() == null) break;

                Color pieceColor = square.getPiece().getColor();
                if (pieceColor == opponentColor) {
                    piecesToBeFlipped.add(square);
                } else if (pieceColor == color) {
                    for (BoardSquare toFlip : piecesToBeFlipped) {
                        toFlip.getPiece().setColor(color);
                    }
                    break;
                } else {
                    break;
                }
                r += direction[0];
                c += direction[1];
            }
        }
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

    public void showValidMoves(Color currentPlayerColor, Color highlightColor) {
        for (int r = 0; r < Constants.NUM_BOARD_SQUARES; r++) {
            for (int c = 0; c < Constants.NUM_BOARD_SQUARES; c++) {
                if (!this.checkValidMove(r, c, currentPlayerColor)) {
                    this.getSquare(r, c).getRectangle().setFill(Constants.BOARD_COLOR);
                } else {
                    this.getSquare(r, c).getRectangle().setFill(highlightColor);
                }
            }
        }
    }

    /**
     * This method clears all the tiles off the board +  resets the board pieces
     */
    public void resetBoard() {
        for (int r = 0; r < Constants.NUM_BOARD_SQUARES; r++) {
            for (int c = 0; c < Constants.NUM_BOARD_SQUARES; c++) {
                this.boardSquares[r][c].removePiece(this.boardPane);
            }
        }

        this.initialPieces();
    }

    /**
     * The erasePossibleMoves method ensures that even if the game "mode" is changed during the
     * game (like human vs human to computer vs computer), there won't be leftover highlighted valid
     * moves from the human.
     */
    public void erasePossibleMoves() {
        for (int r = 0; r < Constants.NUM_BOARD_SQUARES; r++) {
            for (int c = 0; c < Constants.NUM_BOARD_SQUARES; c++) {
                this.getSquare(r, c).getRectangle().setFill(Constants.BOARD_COLOR);
            }
        }
    }

    /**
     * Useful for seeing when the game ends in simulated board. checks if both black and white can't
     * make any more moves -> game over.
     * @return
     */
    public boolean gameOver() {
        return (!this.movesAvailable(Color.BLACK) && !this.movesAvailable(Color.WHITE));
    }

    /**
     * Checks if the . Used for the imaginary board to check if the imaginary plays lead to end of
     * game so it can simulate
     * @param color
     * @return
     */
    private boolean movesAvailable(Color color) {
        for (int r = 0; r < Constants.NUM_BOARD_SQUARES; r++) {
            for (int c = 0; c < Constants.NUM_BOARD_SQUARES; c++) {
                if (checkValidMove(r, c, color)) return true;
            }
        }
        return false;
    }
}
