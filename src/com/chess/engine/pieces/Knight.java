package com.chess.engine.pieces;

import com.chess.engine.Alliance;
import com.chess.engine.board.Board;
import com.chess.engine.board.BoardUtils;
import com.chess.engine.board.Move;
import com.chess.engine.board.Move.AttackMove;
import com.chess.engine.board.Move.MajorMove;
import com.chess.engine.board.Tile;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class  Knight extends Piece {

    private final static int[] moveCoordinates = {-17, -15, -10, -6, 6, 10, 15, 17};

    public Knight(final int piecePosition, final Alliance pieceAlliance) {
        super(piecePosition, pieceAlliance, PieceType.KNIGHT);
    }

    @Override
    public Collection<Move> getLegalMoves(final Board board) {

        final List<Move> legalMoves = new ArrayList<>();

        for (final int cur : moveCoordinates) {

            final int destinationCoordinate = this.piecePosition + cur;

            if(isFirstColumnCase(this.piecePosition, cur) ||
                    isSecondColumnCase(this.piecePosition, cur) ||
                    isSeventhColumnCase(this.piecePosition, cur) ||
                    isEighthColumnCase(this.piecePosition, cur) ) {

                continue;

            }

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

                }
            }

        }

        return Collections.unmodifiableList(legalMoves);
    }

    private static boolean isFirstColumnCase(final int piecePosition, final int offset) {

        return BoardUtils.FIRST_COLUMN[piecePosition] && ((offset == -17) || (offset == -10) || (offset == 6) || (offset == 15));

    }

    private static boolean isSecondColumnCase(final int piecePosition, final int offset) {

        return BoardUtils.SECOND_COLUMN[piecePosition] && ((offset == -10) || (offset == 6));

    }

    private static boolean isSeventhColumnCase(final int piecePosition, final int offset) {

        return BoardUtils.SEVENTH_COLUMN[piecePosition] && ((offset == 10) || (offset == -6));

    }

    private static boolean isEighthColumnCase(final int piecePosition, final int offset) {

        return BoardUtils.EIGHTH_COLUMN[piecePosition] && ((offset == -15) || (offset == -6) || (offset == 10) || (offset == 17));

    }

    @Override
    public String toString() {
        return PieceType.KNIGHT.toString();
    }

}
