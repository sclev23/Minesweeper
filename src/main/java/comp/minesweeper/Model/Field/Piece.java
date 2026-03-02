package comp.minesweeper.Model.Field;

public interface Piece {
    Posn getPosn();

    String getResourcePath();

    void setResourcePath(String rp);

    void setPosn(Posn p);
}
