package othello;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;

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
        if (intelligenceLevel == 0 || this.gameOver(board)) {
            int value = this.boardEval(board, currentPlayerColor);
            return new Move(-1, -1, value);
        }

        Color currentColor = this.numToColor(currentPlayerColor);
        int opponentInt = (currentPlayerColor == Constants.BLACK) ? Constants.WHITE :
                Constants.BLACK;

        List<Move> possibleMoves = this.getValidMoves(board, currentPlayerColor);
        if (possibleMoves.isEmpty()) {
            Move opponentBest = this.getBestMove(board, intelligenceLevel -1, opponentInt);
            return new Move(-1, -1, -opponentBest.getValue());
        }

        Move bestMove = new Move(-1, -1, Constants.LOW_VALUE_MOVE);

        for (Move move : possibleMoves) {
            Board copyBoard = this.copyBoard(board);
            copyBoard.placePiece(move.getRow(), move.getCol(), currentColor);

            Move oppBestMove = this.getBestMove(copyBoard, intelligenceLevel-1, opponentInt);
            int moveValue = this.boardEval(copyBoard, currentPlayerColor) - oppBestMove.getValue();

            if (moveValue > bestMove.getValue()) {
                bestMove = new Move(move.getRow(), move.getCol(), moveValue);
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

    public int boardEval(Board board, int colorInt) {
        Color playerColor = this.numToColor(colorInt);
        Color oppColor = (playerColor == Color.BLACK) ? Color.WHITE : Color.BLACK;
        int scoreSum = 0;

        for (int r = 0; r < Constants.NUM_BOARD_SQUARES; r++) {
            for (int c = 0; c < Constants.NUM_BOARD_SQUARES; c++) {
                if (!board.spotEmpty(r, c)) {
                    Color pieceColor = board.getSquare(r, c).getPiece().getColor();
                    int value = Constants.BOARD_WEIGHTS[r][c];
                    if (pieceColor == playerColor) scoreSum += value;
                    else scoreSum -= value;
                }
            }
        }
        return scoreSum;
    }

    private Color numToColor(int color) {
        return (color == Constants.BLACK) ? Color.BLACK : Color.WHITE;
    }
}

