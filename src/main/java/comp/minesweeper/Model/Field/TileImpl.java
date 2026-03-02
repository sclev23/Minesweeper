package comp.minesweeper.Model.Field;

public class TileImpl implements Tile{
    private boolean revealed;
    private boolean flagged;
    private Posn position;
    private String resourcePath;

    public TileImpl() {
        this.revealed = false;
        this.flagged = false;
        this.resourcePath = "base.png";
    }

    @Override
    public Posn getPosn() {
        return position;
    }

    @Override
    public String getResourcePath() {
        return resourcePath;
    }

    @Override
    public void setResourcePath(String rp) {
        resourcePath = rp;
    }

    @Override
    public void setPosn(Posn p) {
        position = p;
    }

    @Override
    public boolean isRevealed() {
        return revealed;
    }

    @Override
    public void setRevealed(boolean s) {
        revealed = s;
        if (s) {
            resourcePath = "base_empty.png";
            flagged = false;
        }
    }

    @Override
    public boolean isFlagged() {
        return flagged;
    }

    @Override
    public void setFlagged(boolean s) {
        flagged = s;
        if (s) {
            setResourcePath("flag.png");
        } else {
            setResourcePath("base.png");
        }
    }
}
