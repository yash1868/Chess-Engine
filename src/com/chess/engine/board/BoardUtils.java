package com.chess.engine.board;

public class BoardUtils {

    public static final boolean[] FIRST_COLUMN = initializeColumn(0);
    public static final boolean[] SECOND_COLUMN = initializeColumn(1);
    public static final boolean[] SEVENTH_COLUMN = initializeColumn(2);
    public static final boolean[] EIGHTH_COLUMN = initializeColumn(3);

    public static final boolean[] SECOND_ROW = initializeRow(2);
    public static final boolean[] SEVENTH_ROW = initializeRow(7);

    public static final int NUM_TILES = 64;
    public static final int NUM_TILES_PER_ROW = 8;

    private BoardUtils() {
        throw new RuntimeException("You cannot instantiate me !");
    }

    public static boolean isValidTileCoordinate(final int cor) {
        return (cor >= 0 && cor < NUM_TILES);
    }

    private static boolean[] initializeColumn(final int col) {

        boolean[] boardArray = new boolean[NUM_TILES];

        for (int i = 0; i < NUM_TILES_PER_ROW; i++) {
            boardArray[NUM_TILES_PER_ROW * i + col] = true;
        }

        return boardArray;
    }

    private static boolean[] initializeRow(final int row) {

        boolean[] boardArray = new boolean[NUM_TILES];

        final int start = (row - 1) * NUM_TILES_PER_ROW;
        final int end = start + 8;

        for (int i = start; i < end; i++) {
            boardArray[i] = true;
        }

        return boardArray;
    }

}
