package comp.minesweeper.Model.Field;

public class BlankImpl implements Blank{
    private int value;
    private String resourcePath;
    private Posn posn;

    public BlankImpl() {
        this.value = 0;
        this.resourcePath = "";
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
        posn = p;
    }

    @Override
    public int getValue() {
        return value;
    }

    @Override
    public void setValue(int v) {
        value = v;
    }

    @Override
    public void increment() {
        value++;
    }
}
