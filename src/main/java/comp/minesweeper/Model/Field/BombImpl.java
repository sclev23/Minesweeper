package comp.minesweeper.Model.Field;

public class BombImpl implements Bomb{
    private String resourcePath;
    private Posn posn;

    public BombImpl() {
        this.resourcePath = "bomb.png";
    }

    @Override
    public Posn getPosn() {
        return posn;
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
        this.posn = p;
    }
}
