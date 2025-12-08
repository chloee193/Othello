package othello;

import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.util.ArrayList;


public class Referee {
    private Board board;
    private Pane boardPane;
    private Label scoreLabel;
    private Player whitePlayer;
    private Player blackPlayer;
    private Player currentPlayer;
    private int currentPlayerColor; //0 is white, 1 is black

    public Referee(Board board, Pane boardPane, Label scoreLabel) {
        this.board = board;
        this.boardPane = boardPane;
        this.scoreLabel = scoreLabel;
    }

    public void startGame() {
        this.currentPlayer = whitePlayer;
        this.currentPlayerColor = Constants.WHITE;
        this.currentPlayer.takeTurn(this.board, this);
        updateScore();
    }

    public void setPlayers(Player whitePlayer, Player blackPlayer) {
        this.whitePlayer = whitePlayer;
        this.blackPlayer = blackPlayer;
        this.whitePlayer.setNextPlayer(blackPlayer);
        this.blackPlayer.setNextPlayer(whitePlayer);
    }

    public boolean placePiece(int row, int col) {
        Color color = (this.currentPlayerColor == Constants.BLACK) ? Color.BLACK : Color.WHITE;

        if (!checkValidMove(row, col, color)) return false;

        this.board.addPiece(row, col, color);
        this.flipPieces(row, col, color);

        this.nextTurn();
        this.updateScore();
        return true;
    }

    private void nextTurn() {
        if (this.currentPlayerColor == Constants.BLACK) {
            this.currentPlayer = this.whitePlayer;
            this.currentPlayerColor = Constants.WHITE;
        } else {
            this.currentPlayer = this.blackPlayer;
            this.currentPlayerColor = Constants.BLACK;
        }

        this.showValidMoves();
        this.currentPlayer.takeTurn(this.board, this);
    }

    private void updateScore() {
        int blackScore = this.board.countScore(Color.BLACK);
        int whiteScore = this.board.countScore(Color.WHITE);
        this.scoreLabel.setText("Black Score: " + blackScore + "   White Score: " + whiteScore);
    }

    public Player getCurrentPlayer() {
        return this.currentPlayer;
    }

    public Pane getBoardPane() {
        return this.boardPane;
    }

    private boolean checkValidMove(int row, int col, Color color) {
        if (!this.board.spotEmpty(row, col)) return false;

        Color opponentColor = (color == Color.BLACK) ? Color.WHITE : Color.BLACK;
        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
        for (int[] direction : directions) {
            int r = row + direction[0];
            int c = col + direction[1];
            boolean opponentPiecesBetween = false;

            while (r >= 0 && r < Constants.NUM_BOARD_SQUARES && c >= 0 && c < Constants.NUM_BOARD_SQUARES) {
                if (board.getSquare(r, c).getPiece() == null) break;
                Color pieceColor = board.getSquare(r, c).getPiece().getColor();
                if (pieceColor == opponentColor) {
                    opponentPiecesBetween = true;
                } else if (board.getSquare(r, c).getPiece().getColor() == color) {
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
            ArrayList<BoardSquare>  piecesToBeFlipped = new ArrayList<>();

            while (r >= 0 && r < Constants.NUM_BOARD_SQUARES && c >= 0 && c < Constants.NUM_BOARD_SQUARES) {
                BoardSquare square = board.getSquare(r, c);
                if (square.getPiece() == null) break;

                Color pieceColor = square.getPiece().getColor();
                if (pieceColor == opponentColor) {
                    piecesToBeFlipped.add(square);
                } else if (pieceColor == color) {
                    for (BoardSquare toFlip : piecesToBeFlipped) {
                        toFlip.getPiece().setColor(color);
                    }
                    break;
                } else { break;}
                r += direction[0];
                c += direction[1];
            }
        }
    }

    public void showValidMoves() {
        for (int r = 0; r < Constants.NUM_BOARD_SQUARES; r++) {
            for (int c = 0; c < Constants.NUM_BOARD_SQUARES; c++) {
                BoardSquare square = board.getSquare(r, c);
                if (square.getPiece() == null) {
                    square.getRectangle().setFill(Constants.BOARD_COLOR);
                }
            }
        }

        Color playerColor = (this.currentPlayerColor == Constants.BLACK) ? Color.BLACK : Color.WHITE;
        for (int r = 0; r < Constants.NUM_BOARD_SQUARES; r++) {
            for (int c = 0; c < Constants.NUM_BOARD_SQUARES; c++) {
            if (board.spotEmpty(r, c) && checkValidMove(r, c, playerColor)) {
                board.getSquare(r, c).getRectangle().setFill(Constants.VALID_MOVE_COLOR);
            }
            }
        }
    }
}
