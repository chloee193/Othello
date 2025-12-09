package othello;

public interface Player {
    void takeTurn(Board board, Referee referee);
    int getColor();
    Player getNextPlayer();
    void setNextPlayer(Player player);
    boolean isHumanPlayer();

}
