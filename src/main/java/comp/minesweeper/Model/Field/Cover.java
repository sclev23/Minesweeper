package comp.minesweeper.Model.Field;

import comp.minesweeper.Model.Model;

public interface Cover {
    int getWidth();

    int getHeight();

    Tile getTile(Posn p);

    Piece getPiece(Posn p);

    Model.STATUS click(Posn p);

    void flag(Posn p);

    int getTotalFlags();

    void winFlags();

    void chainReveal(Posn p);
}
