package sk.tuke.gamestudio.game.numberlink;

public class Tile {
    private TileForm form;
    private boolean isEnd;
    private int number;
    private int x;
    private int y;


    public Tile(TileForm form, boolean isEnd, int number, int x, int y) {
        this.form = form;
        this.isEnd = isEnd;
        this.number = number;
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public TileForm getForm() {
        return form;
    }

    public void setForm(TileForm form) {
        this.form = form;
    }

    public boolean isEnd() {
        return isEnd;
    }

    public void setEnd(boolean end) {
        isEnd = end;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }
}
