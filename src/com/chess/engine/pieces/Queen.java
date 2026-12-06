package com.chess.engine.pieces;

import com.chess.engine.Alliance;
import com.chess.engine.board.Board;
import com.chess.engine.board.BoardUtils;
import com.chess.engine.board.Move;
import com.chess.engine.board.Move.*;
import com.chess.engine.board.Tile;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Queen extends Piece {

    private final static int[] moveCoordinates = {-9, -8, -7, -1, 1, 7, 8, 9};

    public Queen(final int piecePosition, final Alliance pieceAlliance) {
        super(piecePosition, pieceAlliance, PieceType.QUEEN);
    }

    @Override
    public Collection<Move> getLegalMoves(final Board board) {

        final List <Move> legalMoves = new ArrayList<>();

        for( final int offset : moveCoordinates) {

            int destinationCoordinate = this.piecePosition;

            while(BoardUtils.isValidTileCoordinate(destinationCoordinate)) {

                if(isFirstColumnCase(destinationCoordinate, offset) || isEighthColumnCase(destinationCoordinate, offset)) {
                    break;
                }

                destinationCoordinate += offset;

                if(BoardUtils.isValidTileCoordinate(destinationCoordinate)) {

                    final Tile destinationTile = board.getTile(destinationCoordinate);

                    if(!destinationTile.isOccupied()) {
                        legalMoves.add(new MajorMove(board, this, destinationCoordinate));
                    } else {

                        final Piece destinationPiece = destinationTile.getPiece();
                        final Alliance destinationPieceAlliance = destinationPiece.getPieceAlliance();

                        if(this.pieceAlliance != destinationPieceAlliance) {
                            legalMoves.add(new AttackMove(board, this, destinationCoordinate, destinationPiece));
                        }

                        break;
                    }

                }

            }

        }

        return Collections.unmodifiableList(legalMoves);
    }

    private static boolean isFirstColumnCase(final int piecePosition, final int offset) {
        return BoardUtils.FIRST_COLUMN[piecePosition] && ((offset == -9) || (offset == 7) || (offset == -1));
    }

    private static boolean isEighthColumnCase(final int piecePosition, final int offset) {
        return BoardUtils.EIGHTH_COLUMN[piecePosition] && ((offset == -7) || (offset == 9) || (offset == 1));
    }

    @Override
    public String toString() {
        return PieceType.QUEEN.toString();
    }

}
