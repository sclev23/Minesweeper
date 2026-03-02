package comp.minesweeper.Model.Field;

public interface Bomb extends Piece{
    Posn getPosn();

    String getResourcePath();

    void setPosn(Posn p);
}
