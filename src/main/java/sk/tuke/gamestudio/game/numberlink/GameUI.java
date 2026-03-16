package sk.tuke.gamestudio.game.numberlink;

public class GameUI {
    public void printField(int rowCount, int colCount, Tile[][] tiles) {

        System.out.print("    ");
        for (int c = 0; c < colCount; c++) {
            System.out.print((c + 1) + " ");
        }
        System.out.println();

        System.out.print("  ┌");
        for (int c = 0; c < colCount * 2 + 1; c++) {
            System.out.print("─");
        }
        System.out.println("┐");

        for (int r = 0; r < rowCount; r++) {

            System.out.print((r + 1) + " │");

            for (int c = 0; c < colCount; c++) {

                Tile t = tiles[r][c];

                System.out.print(" ");

                if (t.isEnd()) {
                    System.out.print(t.getNumber());
                } else {
                    System.out.print(t.getForm().getIcon());
                }
            }

            System.out.println(" │");
        }

        System.out.print("  └");
        for (int c = 0; c < colCount * 2 + 1; c++) {
            System.out.print("─");
        }
        System.out.println("┘");
    }

    public void printField1(int rowCount, int colCount, Tile[][] tiles) {

        System.out.print("  ┌");
        for (int c = 1; c < colCount+1; c++) {
            System.out.print("─" + c);
        }
        System.out.println("─┐");

        for (int r = 0; r < rowCount; r++) {

            System.out.print("  " + (r + 1));

            for (int c = 0; c < colCount; c++) {

                Tile t = tiles[r][c];

                System.out.print(" ");

                if (t.isEnd()) {
                    System.out.print(t.getNumber());
                } else {
                    System.out.print(t.getForm().getIcon());
                }
            }

            System.out.println(" │");
        }

        System.out.print("  └");
        for (int c = 0; c < colCount * 2 + 1; c++) {
            System.out.print("─");
        }
        System.out.println("┘");
    }
}

