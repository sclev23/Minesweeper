package comp.minesweeper.Model.Field;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BoardImpl implements Board {
    private final Piece[][] field;
    private final int width;
    private final int height;
    private int totalBombs;
    private final Random random = new Random();
    private final List<Bomb> bombs = new ArrayList<>();
    private final List<Blank> blanks = new ArrayList<>();

    public BoardImpl(int width, int height, int b) {
        this.field = new Piece[height][width];
        this.height = height;
        this.width = width;
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                field[i][j] = null;
            }
        }
        init(b);
    }

    @Override
    public void init(int numBombs) {
        // Create bombs randomly
        totalBombs = numBombs;
        for (int n = 0; n < numBombs; n++) {
            assignSpace(new BombImpl());
        }

        // Create Blanks in adjacent spaces of each bomb and increment
        for (Bomb b : bombs) {
            Posn position = b.getPosn();
            for (int i = -1; i < 2; i++) {
                for (int j = -1; j < 2; j++) {
                    // Check for in bounds
                    if (position.getRow() + i < 0
                            || position.getRow() + i >= field.length
                            || position.getCol() + j < 0
                            || position.getCol() + j >= field[0].length) {
                        continue;
                    }
                    // Differentiate between bombs and blanks present
                    int toRow = position.getRow() + i;
                    int toCol = position.getCol() + j;

                    if (field[toRow][toCol] instanceof Bomb) {
                        continue;
                    } else if (field[toRow][toCol] instanceof Blank) {
                        ((Blank) field[toRow][toCol]).increment();
                    } else {
                        Blank blank = new BlankImpl();
                        field[toRow][toCol] = blank;
                        blanks.add(blank);
                        blank.increment();
                        blank.setPosn(new Posn(toRow, toCol));
                    }
                }
            }
            for (Blank n : blanks) {
                n.setResourcePath(n.getValue() + ".png");
            }
        }
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public Piece getPiece(Posn p) {
        return field[p.getRow()][p.getCol()];
    }

    @Override
    public List<Bomb> getBombs() {
        return bombs;
    }

    @Override
    public int getTotalBombs() {
        return totalBombs;
    }

    private void assignSpace(Bomb b) {
        int rrow = random.nextInt(0, height);
        int rcol = random.nextInt(0, width);
        if (field[rrow][rcol] != null) {
            assignSpace(b);
        } else {
            field[rrow][rcol] = b;
            b.setPosn(new Posn(rrow, rcol));
            bombs.add(b);
        }
    }





    public void draw(Board b) {
        for (int i = 0; i < b.getHeight(); i++) {
            for (int j = 0; j < b.getWidth(); j++) {
                if (field[i][j] instanceof Bomb) {
                    System.out.print("[X]");
                } else if (field[i][j] instanceof Blank) {
                    System.out.print("[" + ((Blank) field[i][j]).getValue() + "]");
                } else {
                    System.out.print("[ ]");
                }
            }
            System.out.println();
        }
    }

    public static void main(String args[]) {
        BoardImpl board = new BoardImpl(5, 4, 5);
        board.draw(board);
    }
}