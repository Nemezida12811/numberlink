package sk.tuke.gamestudio.game.numberlink;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        GameUI gameUI = new GameUI();
        Scanner scanner = new Scanner(System.in);

        Field level = new Field(5, 5, 2);
        level.generateField();
        gameUI.printField(5, 5, level.getTiles());

        int row;
        int col;
        int num;
        while (!isSolved(level)){
            System.out.print("Set row, col, num: ");
            row = scanner.nextInt();
            col = scanner.nextInt();
            num = scanner.nextInt();
            level.placePipe(row-1, col-1, num);
            gameUI.printField(5, 5, level.getTiles());
        }
        System.out.print("YOU WIN!");
    }

    private static boolean isSolved(Field level) {
        Tile[][] tiles = level.getTiles();

        for (int r = 0; r < level.getRowCount(); r++) {
            for (int c = 0; c < level.getColCount(); c++) {
                Tile tile = tiles[r][c];

                if (!tile.isEnd()) continue;

                int num = tile.getNumber();
                int curR = r, curC = c;
                int prevR = -1, prevC = -1;
                boolean reachedOtherEnd = false;

                while (true) {
                    List<Tile> neighbors = level.getNeighboringTilesList(curR, curC);
                    Tile next = null;

                    for (Tile neighbor : neighbors) {
                        if (neighbor.getNumber() == num
                                && !(neighbor.getY() == prevR && neighbor.getX() == prevC)) {
                            next = neighbor;
                            break;
                        }
                    }

                    if (next == null) break;

                    if (next.isEnd()) {
                        reachedOtherEnd = true;
                        break;
                    }

                    prevR = curR;
                    prevC = curC;
                    curR = next.getY();
                    curC = next.getX();
                }

                if (!reachedOtherEnd) return false;
            }
        }
        return true;
    }
}
