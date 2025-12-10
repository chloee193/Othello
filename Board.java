package othello;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.util.ArrayList;


/**
 * The Board manages the game's board. It encapsulates "smart squares," which make up the board.
 * It handles a lot of the game functionality, like the flipping, piece placement, highlighting
 * moves, scoring and resetting the board.
 */
public class Board {
    private final BoardSquare[][] boardSquares;
    private final Pane boardPane;

    /**
     *Makes a board on the boardPane, which is used for most of the game stuff to happen on. It
     * initializes the board squares and the first 4 pieces in the middle.
     * @param boardPane pane with board
     */
    public Board(Pane boardPane) {
        this.boardPane = boardPane;
        this.boardSquares = new BoardSquare[Constants.NUM_BOARD_SQUARES][Constants.NUM_BOARD_SQUARES];
        this.createBoardSquares();
        this.initialPieces();
    }

    /**
     * makes the board squares, goes through the rows and columns to get a boardSquares arraylist
     * that stores positions on the board. useful for game functionality later.
     */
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

    /**
     *     creates the initial 4 pieces
     */
    public void initialPieces() {
        this.addPiece(3,3, Color.WHITE);
        this.addPiece(4,4, Color.WHITE);
        this.addPiece(3,4, Color.BLACK);
        this.addPiece(4,3, Color.BLACK);
    }

    /**
     * turns x and y coordinates into row and column by diving and rounding
     * @param x coordinate
     * @param y coordinate
     * @return returns the row and column if it was on the board
     */
    public int[] getSquareLocation(double x, double y) {
        int col = (int)(x/Constants.SQUARE_WIDTH);
        int row = (int)(y/Constants.SQUARE_WIDTH);
        if (row < 0 || row >= Constants.NUM_BOARD_SQUARES || col < 0 ||
                col >= Constants.NUM_BOARD_SQUARES) {
            return null;
        }

        return new int[]{row, col};
    }

    /**
     * checks if a move can be done, checks all directions and sees if there are pieces between.
     * @param row to be checked
     * @param col to be checked
     * @param color of the piece
     * @return true if it's a valid move, false if not
     */
    public boolean checkValidMove(int row, int col, Color color) {
        if (!this.spotEmpty(row, col)) return false;

        Color opponentColor = (color == Color.BLACK) ? Color.WHITE : Color.BLACK;
        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
        for (int[] direction : directions) {
            int r = row + direction[0];
            int c = col + direction[1];
            boolean opponentPiecesBetween = false;

            while (r >= 0 && r < Constants.NUM_BOARD_SQUARES && c >= 0 && c < Constants.NUM_BOARD_SQUARES) {
                if (!this.hasPiece(r, c)) break;
                Color pieceColor = this.getPieceColor(r, c);
                if (pieceColor == opponentColor) {
                    opponentPiecesBetween = true;
                } else if (this.getPieceColor(r, c) == color) {
                    if (opponentPiecesBetween) return true;
                    else break;
                }
                r += direction[0];
                c += direction[1];
            }
        }
        return false;
    }

    /**
     * flips the opponent's pieces when someone or computer plays a chip
     * @param row of the placed piece
     * @param col of the placed piece
     * @param color of the player
     */
     private void flipPieces(int row, int col, Color color) {
        Color opponentColor = (color == Color.BLACK) ? Color.WHITE : Color.BLACK;
        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
        for (int[] direction : directions) {
            int r = row + direction[0];
            int c = col + direction[1];
            ArrayList<int[]> piecesToBeFlipped = new ArrayList<>();

            while (r >= 0 && r < Constants.NUM_BOARD_SQUARES && c >= 0 && c < Constants.NUM_BOARD_SQUARES) {
                if (!this.hasPiece(r, c)) break;
                Color pieceColor = this.getPieceColor(r, c);
                if (pieceColor == opponentColor) {
                    piecesToBeFlipped.add(new int[]{r, c});
                } else if (pieceColor == color) {
                    for (int[] position : piecesToBeFlipped) {
                        this.setPieceColor(position[0], position[1], color);
                    }
                    break;
                }
                r += direction[0];
                c += direction[1];
            }
        }
    }

    /**
     * counts the score by goung through the boardsquares and seeing how many black and white
     * @param color of any type of piece
     * @returns returns the score
     */
    public int countScore(Color color) {
        int score = 0;
        for (int r = 0; r < Constants.NUM_BOARD_SQUARES; r++) {
            for (int c = 0; c < Constants.NUM_BOARD_SQUARES; c++) {
                BoardSquare square = this.boardSquares[r][c];
                if (square.hasPiece() && square.getPieceColor() == color) {
                    score++;
                }
            }
        }
        return score;
    }

    /**
     * shows the valid moves to human player by highlighting them
     * @param currentPlayerColor current player's team
     * @param highlightColor gray
     */
    public void showValidMoves(Color currentPlayerColor, Color highlightColor) {
        for (int r = 0; r < Constants.NUM_BOARD_SQUARES; r++) {
            for (int c = 0; c < Constants.NUM_BOARD_SQUARES; c++) {
                if (!this.checkValidMove(r, c, currentPlayerColor)) {
                    this.highlightSquare(r, c, Constants.BOARD_COLOR);
                } else {
                    this.highlightSquare(r, c, highlightColor);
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
                this.highlightSquare(r, c, Constants.BOARD_COLOR);
            }
        }
    }


    /**
     * adds a piece to a specific location (row, col) on the map
     * @param row where the piece goes
     * @param col where the piece goes
     * @param color color of the piece
     */
    public void addPiece(int row, int col, Color color) {
        Piece piece = new Piece(row, col, this.boardPane, color);
        this.boardSquares[row][col].placePiece(piece);
    }

    /**
     *places the piece down if it can go down there, and calls for the pieces to be flipped
     * @param row where the piece goes
     * @param col where the piece goes
     * @param color color of the piece
     * @return true if the piece can be placed
     */
    public boolean placePiece(int row, int col, Color color) {
        if (!this.checkValidMove(row, col, color)) return false;
        this.addPiece(row, col, color);
        this.flipPieces(row, col, color);
        return true;
    }

    /**
     * Methods to help encamsulate boardsquare
     * @param row row of square
     * @param col col of square
     * @param color of square
     * highlights the squares it's called on a certain color
     */
    private void highlightSquare(int row, int col, Color color) {
        this.boardSquares[row][col].getRectangle().setFill(color);
    }

    /**
     * checks if somewhere has a piece at the row, col it's called
     * @param row of spot
     * @param col of spot
     * @return true if there is a piece
     */
    public boolean hasPiece(int row, int col) { return this.boardSquares[row][col].hasPiece();}

    /**
     * gets the piece color of a piece at a certain spot
     * @param row of the spot
     * @param col of the spot
     * @return Color of the piece or null
     */
    public Color getPieceColor(int row, int col) {
        if (!this.hasPiece(row, col)) return null;
        return this.boardSquares[row][col].getPieceColor();
    }

    /**
     * sets the piece color to something else
     * @param row locations of piece
     * @param col location of piece
     * @param color the color the piece is being set to
     */
    public void setPieceColor(int row, int col, Color color) {
        if (this.hasPiece(row, col)) {
            this.boardSquares[row][col].setPieceColor(color);
        }
    }


    /**
     * checks if there is a piece in a spot
     * @param row being checked
     * @param col being checked
     * @return true if it's empty, false if not
     */
    public boolean spotEmpty(int row, int col) {
        return !this.boardSquares[row][col].hasPiece();
    }

}
