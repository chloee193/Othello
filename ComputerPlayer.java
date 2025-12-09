package othello;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.util.ArrayList;

public class ComputerPlayer implements Player {
    private int color;
    private int level;
    private Player nextPlayer;

    public ComputerPlayer(int color, int level) {
        this.color = color;
        this.level = level;
    }

    @Override
    public void takeTurn(Board board, Referee referee) {
        Move bestMove = getBestMove(board, this.level, color);
        if (bestMove != null) {
            board.placePiece(bestMove.getRow(), bestMove.getCol(), numToColor(color));
        }
        referee.moveOver();
    }

    @Override
    public int getColor() { return this.color;}

    @Override
    public void setNextPlayer(Player nextPlayer) { this.nextPlayer = nextPlayer;}

    @Override
    public Player getNextPlayer() { return this.nextPlayer;}

    public Move getBestMove(Board board, int intelligenceLevel, int currentPlayerColor) {
        ArrayList<Move> validMoves = getValidMoves(board, currentPlayerColor);
        if (validMoves.isEmpty()) {
            return new Move(-1, -1, (intelligenceLevel == 1) ? Integer.MIN_VALUE : 0);
        }

        Move bestMove = null;
        int bestValue = Integer.MIN_VALUE;

        for (Move move : validMoves) {
            Board copyBoard = copyBoard(board);
            copyBoard.placePiece(move.getRow(), move.getCol(), numToColor(currentPlayerColor));

            int moveValue;
            if (intelligenceLevel == 1) {
                moveValue = boardEval(copyBoard, numToColor(currentPlayerColor));
            } else {
                int opponentsColor = (currentPlayerColor == Constants.BLACK) ? Constants.WHITE : Constants.BLACK;
                Move opponentBestMove = getBestMove(copyBoard, intelligenceLevel - 1, opponentsColor);
                moveValue = -opponentBestMove.getValue();
            }

            move.setValue(moveValue);

            if (moveValue > bestValue) {
                bestValue = moveValue;
                bestMove = move;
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

    private ArrayList<Move> getValidMoves(Board board, int playerColor) {
        ArrayList<Move> possibleMoves = new ArrayList<>();
        Color color = numToColor(playerColor);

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

    public int boardEval(Board board, Color playerColor) {
        int scoreSum = 0;
        for (int r = 0; r < Constants.NUM_BOARD_SQUARES; r++) {
            for (int c = 0; c < Constants.NUM_BOARD_SQUARES; c++) {
                if (board.getSquare(r, c).getPiece() != null && board.getSquare(r, c).getPiece().getColor() == playerColor) {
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

