package comp.minesweeper.Model.Field;

import java.util.List;

public interface Board {
    void init(int numBombs);

    int getWidth();

    int getHeight();

    Piece getPiece(Posn p);

    List<Bomb> getBombs();

    int getTotalBombs();

    enum RESULT {
        CONTINUE, BOOM;
    }
}
