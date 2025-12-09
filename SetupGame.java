package othello;

public class SetupGame {
    private final Game game;
    private Player whitePlayer;
    private Player blackPlayer;
    public SetupGame(Game game) {
        this.game = game;
    }

    public void startGame(Player whitePlayer, Player blackPlayer) {
        this.whitePlayer = whitePlayer;
        this.blackPlayer = blackPlayer;
        this.game.setPlayers(whitePlayer, blackPlayer);
        this.game.startGame();
    }

    public void resetGame() {
        this.game.getBoard().resetBoard();
        if (this.whitePlayer != null && this.blackPlayer != null) {
            this.startGame(this.whitePlayer, this.blackPlayer);
        }
    }
}
