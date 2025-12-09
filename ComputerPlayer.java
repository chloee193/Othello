package othello;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import java.util.ArrayList;

public class ComputerPlayer implements Player {
    private int color;
    private int level; // 0 for human, 123 for computer
    private Player nextPlayer;

    public ComputerPlayer(int color, int level) {
        this.color = color;
        this.level = level;
    }

    @Override
    public void takeTurn(Board board, Referee referee) {
        // decide whats the best move based on the setting (0 for human, 1/2/3 for computer)
        Move bestMove = this.getBestMove(board, this.level, this.color);
        if (bestMove != null && bestMove.getRow() != -1 && bestMove.getCol() != -1) {
            board.placePiece(bestMove.getRow(), bestMove.getCol(), this.numToColor(this.color));
        }

        referee.moveOver();
    }

    @Override
    public int getColor() { return this.color;}

    @Override
    public void setNextPlayer(Player nextPlayer) { this.nextPlayer = nextPlayer;}

    @Override
    public Player getNextPlayer() { return this.nextPlayer;}

    @Override
    public boolean isHumanPlayer() { return false;}

    public Move getBestMove(Board board, int intelligenceLevel, int currentPlayerColor) {
        Color currentColor = this.numToColor(currentPlayerColor);
        int opponentInt = (currentPlayerColor == Constants.BLACK) ? Constants.WHITE :
                Constants.BLACK;
        Color opponentColor = numToColor(opponentInt);

        if (gameOver(board)) {
            int currentPlayerScore = board.countScore(currentColor);
            int oppPlayerScore = board.countScore(opponentColor);

            if (currentPlayerScore > oppPlayerScore) return new Move(-1, -1,
                    Constants.HIGH_VALUE_MOVE);
            if (oppPlayerScore > currentPlayerScore) return new Move(-1, -1,
                    Constants.LOW_VALUE_MOVE);
            return new Move(-1, -1, 0);
        }

        ArrayList<Move> possibleMoves = this.getValidMoves(board, currentPlayerColor);

        if (possibleMoves.isEmpty()) {
            Move oppsMove = getBestMove(board, 1, opponentInt);
            int oppsValue = (oppsMove.getRow() != -1) ? oppsMove.getValue() : 0;
            return new Move(-1, -1, -oppsValue);
        }

        Move bestMove = new Move(-1, -1, Integer.MIN_VALUE);

        for (Move move : possibleMoves) {
            Board copyBoard = this.copyBoard(board);
            copyBoard.placePiece(move.getRow(), move.getCol(), currentColor);

            int moveValue;

            if (intelligenceLevel == 1) {
                moveValue = boardEval(copyBoard, currentColor);
            } else if (intelligenceLevel == 2) {
                Move oppsBestMove = getBestMove(copyBoard, 1, opponentInt);
                moveValue = boardEval(copyBoard, currentColor) -oppsBestMove.getValue(); }
                 else  { //intelligenceLevel 3
                    Move oppsBestMove = getBestMove(copyBoard, 1, opponentInt);
                    if (oppsBestMove.getRow() != -1 && oppsBestMove.getCol() != -1) {
                        copyBoard.placePiece(oppsBestMove.getRow(), oppsBestMove.getCol(),
                            opponentColor);
                    }

                    ArrayList<Move> thirdMove = getValidMoves(copyBoard, currentPlayerColor);
                    int nextMoveValue = 0; // stores value of third move
                    if (!thirdMove.isEmpty()) {
                        Move nextBestMove = getBestMove(copyBoard, 1,
                                currentPlayerColor);
                        nextMoveValue = Constants.BOARD_WEIGHTS[nextBestMove.getRow()]
                                [nextBestMove.getCol()];
                    }
                    moveValue = boardEval(copyBoard, currentColor) -
                            ((oppsBestMove != null) ? oppsBestMove.getValue() : 0) + nextMoveValue;
                }
            if (moveValue > bestMove.getValue()) {
                bestMove = new Move(move.getRow(), move.getCol(),moveValue);
            }
        }
        return bestMove;
    }

    private Board copyBoard(Board board) {
        Pane copyPane = new Pane();
        Board copyBoard = new Board(copyPane);
        for (int r = 0; r < Constants.NUM_BOARD_SQUARES; r++) {
            for (int c = 0; c < Constants.NUM_BOARD_SQUARES; c++) {
                if (!board.spotEmpty(r, c)) {
                    Color color = board.getSquare(r, c).getPiece().getColor();
                    copyBoard.addPiece(r, c, color);
                }
            }
        }

        return copyBoard;
    }

    /**
     * Gets the valid moves the computer could execute and stores it in a list
     * @param board the
     * @param playerColor
     * @return
     */
    private ArrayList<Move> getValidMoves(Board board, int playerColor) {
        ArrayList<Move> possibleMoves = new ArrayList<>();
        Color color = this.numToColor(playerColor);

        for (int r = 0; r < Constants.NUM_BOARD_SQUARES; r++) {
            for (int c = 0; c < Constants.NUM_BOARD_SQUARES; c++) {
                if (board.checkValidMove(r, c, color)) {
                    int value = Constants.BOARD_WEIGHTS[r][c];
                    possibleMoves.add(new Move(r, c, value));
                }
            }
        }

        return possibleMoves;
    }

    private boolean gameOver(Board board) {
        boolean whiteMoveExists = false;
        boolean blackMoveExists = false;

        for (int r = 0; r < Constants.NUM_BOARD_SQUARES; r++) {
            for (int c = 0; c < Constants.NUM_BOARD_SQUARES; c++) {
                if (board.checkValidMove(r, c, Color.WHITE)) whiteMoveExists = true;
                if (board.checkValidMove(r, c, Color.BLACK)) blackMoveExists = true;
            }
        }
        return (!blackMoveExists && !whiteMoveExists);
    }

    public int boardEval(Board board, Color playerColor) {
        int scoreSum = 0;
        for (int r = 0; r < Constants.NUM_BOARD_SQUARES; r++) {
            for (int c = 0; c < Constants.NUM_BOARD_SQUARES; c++) {
                if (board.getSquare(r, c).getPiece() != null &&
                        board.getSquare(r, c).getPiece().getColor() == playerColor) {
                    scoreSum += Constants.BOARD_WEIGHTS[r][c];
                }
            }
        }
        return scoreSum;
    }

    private Color numToColor(int color) {
        return (color == Constants.BLACK) ? Color.BLACK : Color.WHITE;
    }
}

