package comp.minesweeper.Model.Field;

public interface Tile {
    Posn getPosn();

    String getResourcePath();

    void setResourcePath(String rp);

    void setPosn(Posn p);

    boolean isRevealed();

    void setRevealed(boolean s);

    boolean isFlagged();

    void setFlagged(boolean s);
}
