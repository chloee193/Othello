package othello;

/**
 * Defines the behavior of a player (computer and human), methods for taking turns, getting color,
 * getting the next player, setting the next player, and a boolean if they're human
 */
public interface Player {
    //executes the turn code
    void takeTurn(Board board, Referee referee);
    //gets the integer for the player's color
    int getColor();
    //returns next player
    Player getNextPlayer();
    //sets next player
    void setNextPlayer(Player player);
    //true if human, false if not
    boolean isHumanPlayer();

}
