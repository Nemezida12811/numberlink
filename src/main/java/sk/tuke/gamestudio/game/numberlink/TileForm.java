package sk.tuke.gamestudio.game.numberlink;

import java.util.Set;

public enum TileForm {

    EMPTY('.'),

    TOP_BOTTOM('║'),
    LEFT_RIGHT('═'),

    TOP_RIGHT('╚'),
    TOP_LEFT('╝'),
    BOTTOM_RIGHT('╔'),
    BOTTOM_LEFT('╗');

    private final char icon;

    TileForm(char icon) {
        this.icon = icon;
    }

    public char getIcon() {
        return icon;
    }

    public static TileForm fromDirections(Set<Direction> dirs) {

        if (dirs.contains(Direction.TOP) && dirs.contains(Direction.BOTTOM))
            return TOP_BOTTOM;

        if (dirs.contains(Direction.LEFT) && dirs.contains(Direction.RIGHT))
            return LEFT_RIGHT;

        if (dirs.contains(Direction.TOP) && dirs.contains(Direction.RIGHT))
            return TOP_RIGHT;

        if (dirs.contains(Direction.TOP) && dirs.contains(Direction.LEFT))
            return TOP_LEFT;

        if (dirs.contains(Direction.BOTTOM) && dirs.contains(Direction.RIGHT))
            return BOTTOM_RIGHT;

        if (dirs.contains(Direction.BOTTOM) && dirs.contains(Direction.LEFT))
            return BOTTOM_LEFT;

        if (dirs.contains(Direction.TOP) || dirs.contains(Direction.BOTTOM))
            return TOP_BOTTOM;

        if (dirs.contains(Direction.LEFT) || dirs.contains(Direction.RIGHT))
            return LEFT_RIGHT;

        return EMPTY;
    }
}