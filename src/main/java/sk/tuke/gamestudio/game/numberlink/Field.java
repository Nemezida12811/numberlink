package sk.tuke.gamestudio.game.numberlink;

import java.util.*;

public class Field {
    private Tile[][] tiles;
    private int rowCount;
    private int colCount;
    private int numCount;

    public Field(int rowCount, int colCount, int numCount) {
        this.rowCount = rowCount;
        this.colCount = colCount;
        this.numCount = numCount;
        this.generateField();
    }

    public void generateField() {

        tiles = new Tile[rowCount][colCount];

        for (int r = 0; r < rowCount; r++) {
            for (int c = 0; c < colCount; c++) {
                tiles[r][c] = new Tile(TileForm.EMPTY, false, 0, c, r);
            }
        }

        Random random = new Random();

        for (int n = 1; n <= numCount; n++) {

            int r1, c1, r2, c2;

            do {
                r1 = random.nextInt(rowCount);
                c1 = random.nextInt(colCount);
            } while (tiles[r1][c1].isEnd());

            do {
                r2 = random.nextInt(rowCount);
                c2 = random.nextInt(colCount);
            } while (tiles[r2][c2].isEnd() || (r1 == r2 && c1 == c2));

            tiles[r1][c1] = new Tile(TileForm.EMPTY, true, n, c1, r1);
            tiles[r2][c2] = new Tile(TileForm.EMPTY, true, n, c2, r2);
        }
    }

    public void placePipe(int row, int col, int num){
        if (tiles[row][col].getNumber() != 0) return;
        List<Tile> neighbors = getNeighboringTilesList(row, col);
        for (Tile tile : neighbors){
            if (tile.getNumber() == num){
                this.tiles[row][col].setNumber(num);
                determinePipeShape(this.tiles[row][col]);
                determinePipeShape(tile);
            }
        }
    }

    public List<Tile> getNeighboringTilesList(int row, int col) {
        List<Tile> neighbors = new ArrayList<>();

        if (row > 0) neighbors.add(tiles[row-1][col]);
        if (row < rowCount-1) neighbors.add(tiles[row+1][col]);
        if (col > 0) neighbors.add(tiles[row][col-1]);
        if (col < colCount-1) neighbors.add(tiles[row][col+1]);

        return neighbors;
    }

    public void determinePipeShape(Tile tile) {

        int row = tile.getY();
        int col = tile.getX();
        int num = tile.getNumber();

        Set<Direction> dirs = new HashSet<>();

        if (row > 0 && tiles[row-1][col].getNumber() == num)
            dirs.add(Direction.TOP);

        if (row < rowCount-1 && tiles[row+1][col].getNumber() == num)
            dirs.add(Direction.BOTTOM);

        if (col > 0 && tiles[row][col-1].getNumber() == num)
            dirs.add(Direction.LEFT);

        if (col < colCount-1 && tiles[row][col+1].getNumber() == num)
            dirs.add(Direction.RIGHT);

        tile.setForm(TileForm.fromDirections(dirs));
    }


    public Tile[][] getTiles() {
        return tiles;
    }

    public void setTiles(Tile[][] tiles) {
        this.tiles = tiles;
    }

    public int getRowCount() {
        return rowCount;
    }

    public void setRowCount(int rowCount) {
        this.rowCount = rowCount;
    }

    public int getColCount() {
        return colCount;
    }

    public void setColCount(int colCount) {
        this.colCount = colCount;
    }

    public int getNumCount() {
        return numCount;
    }

    public void setNumCount(int numCount) {
        this.numCount = numCount;
    }
}
