package othello;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * ComputerPlayer is in charge of the minimax functionality of the game. it implements the player
 * interface, and has 3 levels of AI that play othello at different levels
 */
public class ComputerPlayer implements Player {
    private final int color;
    private final int level; // 0 for human, 1-3 for computer
    private Player nextPlayer;

    /**
     * Creates a computer player that takes a color and an intelligence level
     * @param color of the player
     * @param level smartness of the player
     */
    public ComputerPlayer(int color, int level) {
        this.color = color;
        this.level = level;
    }

    /**
     * Does the player's turn, finds the best move and places the piece
     * @param board of the game
     * @param referee controls the player's turns
     */
    @Override
    public void takeTurn(Board board, Referee referee) {
        // Decides the best move based on the AI level
        Move bestMove = this.getBestMove(board, this.level, this.color, Constants.LOW_VALUE_MOVE, -Constants.LOW_VALUE_MOVE);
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
     * Finds the best move for the AI to play. Uses minimax AI with alpha-beta pruning.
     */
    public Move getBestMove(Board board, int intelligenceLevel, int currentPlayerColor, int alpha, int beta) {
        if (intelligenceLevel == 0 || this.gameOver(board)) {
            int value = this.boardEval(board, currentPlayerColor);
            return new Move(-1, -1, value);
        }

        Color currentColor = this.numToColor(currentPlayerColor);
        int opponentInt = (currentPlayerColor == Constants.BLACK) ? Constants.WHITE :
                Constants.BLACK;

        List<Move> possibleMoves = this.getValidMoves(board, currentPlayerColor);
        if (possibleMoves.isEmpty()) {
            Move opponentBest = this.getBestMove(board, intelligenceLevel -1, opponentInt, -beta, -alpha);
            return new Move(-1, -1, -opponentBest.getValue());
        }

        Move bestMove = new Move(-1, -1, Constants.LOW_VALUE_MOVE);

        for (Move move : possibleMoves) {
            Board copyBoard = this.copyBoard(board);
            copyBoard.placePiece(move.getRow(), move.getCol(), currentColor);

            Move oppBestMove = this.getBestMove(copyBoard, intelligenceLevel-1, opponentInt, -beta, -alpha);
            int moveValue = -oppBestMove.getValue();

            if (moveValue > bestMove.getValue()) {
                bestMove = new Move(move.getRow(), move.getCol(), moveValue);
            }

            alpha = Math.max(alpha, moveValue);
            if (alpha >= beta) break; // prune remaining moves
        }
        return bestMove;
    }


    /**
     * Copy board for AI to test potential moves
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
     * Game over when neither player can make a move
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
     * Evaluates the value of moves using heuristics (board weights, number of pieces, and available
     * moves)
     */
    public int boardEval(Board board, int colorInt) {
        Color playerColor = this.numToColor(colorInt);
        int opponentInt = (colorInt == Constants.BLACK) ? Constants.WHITE : Constants.BLACK;
        Color opponentColor = this.numToColor(opponentInt);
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


        // Considers # of pieces after from a move
        int pieceDiff = board.countScore(playerColor) - board.countScore(opponentColor);
        scoreSum += pieceDiff * 5;

        // Mobility (difference in # of valid moves between the players)
        int mobility = getValidMoves(board, colorInt).size() - getValidMoves(board, opponentInt).size();
        scoreSum += mobility * 3;

        return scoreSum;
    }

    /**
     * Converts number value (0/1) into colors (white/black)
     */
    private Color numToColor(int color) {
        return (color == Constants.BLACK) ? Color.BLACK : Color.WHITE;
    }
}

