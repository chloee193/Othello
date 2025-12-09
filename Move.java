package othello;

public class Move {
    private final int row;
    private final int col;
    private int value;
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