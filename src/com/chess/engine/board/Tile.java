package com.chess.engine.board;

import com.chess.engine.pieces.Piece;

import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public abstract class Tile {

    protected final int coordinate;

    public static Tile createTile(final int coordinate, final Piece piece) {
        if(piece != null) {
            return new occupiedTile(coordinate, piece);
        } else {
            return empty_tiles.get(coordinate);
        }
    }

    private Tile(final int coordinate) {
        this.coordinate = coordinate;
    }
    
    private static final Map<Integer, emptyTile> empty_tiles = createAllEmptyTiles();

    private static Map<Integer, emptyTile> createAllEmptyTiles() {

        final HashMap<Integer, emptyTile> emptyTileMap = new HashMap<>();

        for (int i = 0; i < BoardUtils.NUM_TILES; i++) {
            emptyTileMap.put(i, new emptyTile(i));
        }

        return Collections.unmodifiableMap(emptyTileMap);
    }

    public abstract boolean isOccupied();
    public abstract Piece getPiece();

    public static final class emptyTile extends Tile {

        private emptyTile(final int coordinate) {
            super(coordinate);
        }

        @Override
        public boolean isOccupied() {
            return false;
        }

        @Override
        public Piece getPiece() {
            return null;
        }

        @Override
        public String toString() {
            return "-";
        }

    }

    public static final class occupiedTile extends Tile {

        private final Piece pieceOnTile;

        private occupiedTile(final int coordinate, final Piece pieceOnTile) {
            super(coordinate);
            this.pieceOnTile = pieceOnTile;
        }

        @Override
        public boolean isOccupied() {
            return true;
        }

        @Override
        public Piece getPiece() {
            return this.pieceOnTile;
        }

        @Override
        public String toString() {
            return getPiece().getPieceAlliance().isBlack() ? getPiece().toString().toLowerCase(Locale.ROOT) :
                    getPiece().toString();
        }

    }
}
