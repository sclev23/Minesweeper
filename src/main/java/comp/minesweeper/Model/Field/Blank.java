package comp.minesweeper.Model.Field;

public interface Blank extends Piece{
    Posn getPosn();

    String getResourcePath();

    void setPosn(Posn p);

    int getValue();

    void setValue(int v);

    void increment();
}
