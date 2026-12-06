package com.chess.engine.pieces;

import com.chess.engine.Alliance;
import com.chess.engine.board.Board;
import com.chess.engine.board.BoardUtils;
import com.chess.engine.board.Move;
import com.chess.engine.board.Move.*;
import com.chess.engine.board.Tile;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class King extends Piece {

    private final static int[] moveCoordinates = {-9, -8, -7, -1, 1, 7, 8, 9};

    public King(final int piecePosition, final Alliance pieceAlliance) {
        super(piecePosition, pieceAlliance, PieceType.KING);
    }

    @Override
    public Collection<Move> getLegalMoves(final Board board) {

        final List <Move> legalMoves = new ArrayList<>();

        for (final int offset : moveCoordinates) {

            final int destinationCoordinate = this.piecePosition + offset;

            if(BoardUtils.isValidTileCoordinate(destinationCoordinate)) {

                final Tile destinationTile = board.getTile(destinationCoordinate);

                if(isFirstColumnCase(this.piecePosition, offset) || isEighthColumnCase(this.piecePosition, offset)) {
                    continue;
                }

                if(!destinationTile.isOccupied()) {
                    legalMoves.add(new MajorMove(board, this, destinationCoordinate));
                } else {

                    final Piece pieceOnDestination = destinationTile.getPiece();
                    final Alliance destinationPieceAlliance = pieceOnDestination.getPieceAlliance();

                    if(this.pieceAlliance != destinationPieceAlliance) {
                        legalMoves.add(new AttackMove(board, this, destinationCoordinate, pieceOnDestination));
                    }
                }

            }

        }

        return List.of();
    }

    private static boolean isFirstColumnCase(final int piecePosition, final int offset) {
        return BoardUtils.FIRST_COLUMN[piecePosition] && ((offset == -9) || (offset == 7) || (offset == -1));
    }

    private static boolean isEighthColumnCase(final int piecePosition, final int offset) {
        return BoardUtils.EIGHTH_COLUMN[piecePosition] && ((offset == -7) || (offset == 9) || (offset == 1));
    }

    @Override
    public String toString() {
        return PieceType.KING.toString();
    }

}
