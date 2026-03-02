package comp.minesweeper.Controller;

import comp.minesweeper.Model.Field.Board;
import comp.minesweeper.Model.Field.Cover;
import comp.minesweeper.Model.Field.Posn;
import comp.minesweeper.Model.Model;

public class ControllerImpl implements Controller{
    private final Model model;

    public ControllerImpl(Model m) {
        this.model = m;
    }

    @Override
    public void click(Posn p) {
        if (model.getStatus() == Model.STATUS.IN_PROGRESS) {
            model.click(p);
        }
    }

    @Override
    public void flag(Posn p) {
        if (model.getStatus() == Model.STATUS.IN_PROGRESS) {
            model.flag(p);
        }
    }

    @Override
    public void startGame(int w, int h, int b) {
        model.setStatus(Model.STATUS.IN_PROGRESS);
        model.startGame(w, h, b);
    }
}
