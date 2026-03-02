package comp.minesweeper.Model;

import comp.minesweeper.Model.Field.*;

import java.util.ArrayList;
import java.util.List;

public class ModelImpl implements Model, Subject{
    private Board board;
    private Cover cover;
    private STATUS status;
    private final List<Observer> observers = new ArrayList<>();
    private String mode;

    public ModelImpl() {
        this.board = new BoardImpl(10, 10, 10);
        this.cover = new CoverImpl(board);
        this.status = STATUS.IN_PROGRESS;
        this.mode = "easy";
    }

    @Override
    public void click(Posn p) {
        status = cover.click(p);
        notifyObservers();
    }

    @Override
    public void flag(Posn p) {
        cover.flag(p);
        if (cover.getTotalFlags() == 0 && checkWin()) {
            cover.winFlags();
            status = STATUS.END_GAME;
        }
        notifyObservers();
    }

    @Override
    public void startGame(int w, int h, int b) {
        status = STATUS.IN_PROGRESS;
        board = new BoardImpl(w, h, b);
        cover = new CoverImpl(board);
        switch (b) {
            case 10 -> mode = "easy";
            case 40 -> mode = "medium";
            case 100 -> mode = "hard";
        }
        notifyObservers();
    }

    @Override
    public void endGame() {
        status = STATUS.END_GAME;
        notifyObservers();
    }

    @Override
    public STATUS getStatus() {
        return status;
    }

    @Override
    public void setStatus(STATUS s) {
        status = s;
    }

    @Override
    public Piece getPiece(Posn p) {
        return board.getPiece(p);
    }

    @Override
    public Tile getTile(Posn p) {
        return cover.getTile(p);
    }

    @Override
    public int getWidth() {
        return board.getWidth();
    }

    @Override
    public int getHeight() {
        return board.getHeight();
    }

    @Override
    public String getMode() {
        return mode;
    }

    @Override
    public int getTotalFlags() {
        return cover.getTotalFlags();
    }

    @Override
    public boolean checkWin() {
        int winCondition = 0;
        for (Bomb b : board.getBombs()) {
            if (cover.getTile(b.getPosn()).isFlagged()) {
                winCondition++;
            }
        }
        return (winCondition == board.getTotalBombs());
    }

    @Override
    public void addObserver(Observer o) {
        observers.add(o);
    }

    private void notifyObservers() {
        for (Observer o : observers) {
            o.update();
        }
    }
}
