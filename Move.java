package othello;

/**
 * The move class respresent moves that can be made
 * it stores the row and col of a move, which helps the ai pick it's moves
 */
public class Move {
    private final int row;
    private final int col;
    private int value;

    /**
     * makes a move object that takes a row, col and value
     * @param row row of the move
     * @param col col of the move
     * @param value smartness of the move
     */
    public Move(int row, int col, int value) {
        this.row = row;
        this.col = col;
        this.value = value;
    }

    public int getRow() { return this.row;}
    public int getCol() { return this.col;}
    public int getValue() { return this.value;}
    public void setValue(int value) { this.value = value;}
}