package othello;

/**
 * SetupGame is a middleman between the controls and game classes. so it does some of the typical
 * game functions, like starting and resetting the game.
 */
public class SetupGame {
    private final Game game;
    private Player whitePlayer;
    private Player blackPlayer;

    /**
     * constructor for setupgame
     * @param game the game
     */
    public SetupGame(Game game) {
        this.game = game;
    }

    /**
     * constructor for startgame that takes both players
     * @param whitePlayer white pieces
     * @param blackPlayer black pieces
     */
    public void startGame(Player whitePlayer, Player blackPlayer) {
        this.whitePlayer = whitePlayer;
        this.blackPlayer = blackPlayer;
        this.game.setPlayers(whitePlayer, blackPlayer);
        this.game.startGame();
    }

    /**
     * resets the board and starts the game again
     */
    public void resetGame() {
        this.game.getBoard().resetBoard();
        if (this.whitePlayer != null && this.blackPlayer != null) {
            this.startGame(this.whitePlayer, this.blackPlayer);
        }
    }
}
