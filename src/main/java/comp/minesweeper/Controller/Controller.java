package comp.minesweeper.Controller;

import comp.minesweeper.Model.Field.Posn;

public interface Controller {
    void click(Posn p);

    void flag(Posn p);

    void startGame(int w, int h, int b);
}
