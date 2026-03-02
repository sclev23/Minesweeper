package comp.minesweeper.Model;

import comp.minesweeper.Model.Field.Board;
import comp.minesweeper.Model.Field.Piece;
import comp.minesweeper.Model.Field.Posn;
import comp.minesweeper.Model.Field.Tile;

public interface Model {
    void click(Posn p);

    void flag(Posn p);

    void startGame(int w, int h, int b);

    void endGame();

    STATUS getStatus();

    void setStatus(STATUS s);

    Piece getPiece(Posn p);

    Tile getTile(Posn p);

    int getWidth();

    int getHeight();

    String getMode();

    int getTotalFlags();

    boolean checkWin();

    void addObserver(Observer o);

    enum STATUS {
        END_GAME, IN_PROGRESS;
    }
}
