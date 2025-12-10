package othello;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * ComputerPlayer is in charge of the minimax functionality of the game. it implements the player
 * interface, and has 3 levels of ai that play othello at different levels
 */
public class ComputerPlayer implements Player {
    private final int color;
    private final int level; // 0 for human, 1-3 for computer
    private Player nextPlayer;

    /**
     * makes a computer player that takes a color and an intelligence level
     * @param color of the player
     * @param level smartness of the player
     */
    public ComputerPlayer(int color, int level) {
        this.color = color;
        this.level = level;
    }

    /**
     * does the player's turn, finds the best move and places the piece
     * @param board of the game
     * @param referee controls the player's turns
     */
    @Override
    public void takeTurn(Board board, Referee referee) {
        // decide whats the best move based on the setting (0 for human, 1/2/3 for computer)
        Move bestMove = this.getBestMove(board, this.level, this.color);
        if (bestMove != null && bestMove.getRow() != -1 && bestMove.getCol() != -1) {
            board.placePiece(bestMove.getRow(), bestMove.getCol(), this.numToColor(this.color));
        }

        referee.toNextTurn();
    }

   //player interface
    @Override
    public int getColor() { return this.color;}

    @Override
    public void setNextPlayer(Player nextPlayer) { this.nextPlayer = nextPlayer;}

    @Override
    public Player getNextPlayer() { return this.nextPlayer;}

    @Override
    public boolean isHumanPlayer() { return false;}

    /**
     * finds the best move for the AI to play. looks at the weighting on the board and calculates
     * how the points would change for each move to decide.
     * @param board game board
     * @param intelligenceLevel determines how many moves ahead it thinks
     * @param currentPlayerColor the player it's doing it for
     * @return the best move it determines
     */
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
            int moveValue = - oppBestMove.getValue();

            if (moveValue > bestMove.getValue()) {
                bestMove = new Move(move.getRow(), move.getCol(), moveValue);
            }
        }
        return bestMove;
    }


    /**
     * copyboard for the sake of testing moves when there's more than one step thinking ahead
     * @param board fake board
     * @return a board
     */
    private Board copyBoard(Board board) {
        Pane copyPane = new Pane();
        Board copyBoard = new Board(copyPane);
        for (int r = 0; r < Constants.NUM_BOARD_SQUARES; r++) {
            for (int c = 0; c < Constants.NUM_BOARD_SQUARES; c++) {
                if (!board.spotEmpty(r, c)) {
                    Color color = board.getPieceColor(r, c);
                    copyBoard.addPiece(r, c, color);
                }
            }
        }

        return copyBoard;
    }

    /**
     * Gets the valid moves the computer could execute and stores it in a list
     * @param board the board the moves would be happening on
     * @param playerColor player doing the moves
     * @return the possible moves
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

    /**
     * game over when nobody can make a move
     * @param board on the game board
     * @return true when no moves can happen
     */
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

    /**
     * calculates the math behind each turn the ai is calculating. adds up the pieces and flipped
     * pieces to get a value for a move
     * @param board on the game board
     * @param colorInt the number of the player's color white = 0,blakc = 1
     * @return score
     */
    public int boardEval(Board board, int colorInt) {
        Color playerColor = this.numToColor(colorInt);
        int scoreSum = 0;

        for (int r = 0; r < Constants.NUM_BOARD_SQUARES; r++) {
            for (int c = 0; c < Constants.NUM_BOARD_SQUARES; c++) {
                if (!board.spotEmpty(r, c)) {
                    Color pieceColor = board.getPieceColor(r, c);
                    int value = Constants.BOARD_WEIGHTS[r][c];
                    if (pieceColor == playerColor) scoreSum += value;
                    else scoreSum -= value;
                }
            }
        }
        return scoreSum;
    }

    /**
     * turns a number value (0 or 1) into colors (white/black)
     * @param color
     * @return
     */
    private Color numToColor(int color) {
        return (color == Constants.BLACK) ? Color.BLACK : Color.WHITE;
    }
}

