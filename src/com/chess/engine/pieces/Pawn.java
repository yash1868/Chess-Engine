package com.chess.engine.pieces;

import com.chess.engine.Alliance;
import com.chess.engine.board.Board;
import com.chess.engine.board.BoardUtils;
import com.chess.engine.board.Move;
import com.chess.engine.board.Move.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Pawn extends Piece {

    private final static int[] moveCoordinates = {7, 8, 9, 16};

    public Pawn(final int piecePosition, final Alliance pieceAlliance) {
        super(piecePosition, pieceAlliance, PieceType.PAWN);
    }

    @Override
    public Collection<Move> getLegalMoves(final Board board) {

        final List <Move> legalMoves = new ArrayList<>();

        for (final int offset : moveCoordinates) {

            final int destinationCoordinate = this.piecePosition + (this.getPieceAlliance().getDirection());

            if(!BoardUtils.isValidTileCoordinate(destinationCoordinate)) {
                continue;
            }

            if(offset == 8 && !board.getTile(destinationCoordinate).isOccupied()) {
                legalMoves.add(new MajorMove(board, this, destinationCoordinate));
            }
            else if (offset == 16 && this.isFirstMove() &&
                    ((BoardUtils.SECOND_ROW[this.piecePosition] && this.getPieceAlliance().isBlack()) ||
                    (BoardUtils.SEVENTH_ROW[this.piecePosition] && this.getPieceAlliance().isWhite()))) {

                final int behindDestinationCoordinate = this.piecePosition + (this.pieceAlliance  .getDirection() * 8);

                if(!board.getTile(behindDestinationCoordinate).isOccupied() &&
                    !board.getTile(destinationCoordinate).isOccupied()) {

                    legalMoves.add(new MajorMove(board, this, destinationCoordinate));
                }
            }
            else if (offset == 7 &&
                    !((BoardUtils.EIGHTH_COLUMN[this.piecePosition] && this.pieceAlliance.isWhite()) ||
                    (BoardUtils.FIRST_COLUMN[this.piecePosition] && this.pieceAlliance.isBlack()))) {

                if(board.getTile(destinationCoordinate).isOccupied()) {
                    final Piece pieceOnDestination = board.getTile(destinationCoordinate).getPiece();
                    if(this.pieceAlliance != pieceOnDestination.getPieceAlliance()) {
                        // Pawn Promotion yet to be handled
                        legalMoves.add(new AttackMove(board, this, destinationCoordinate, pieceOnDestination));
                    }
                }
            }
            else if (offset == 9 &&
                    ((BoardUtils.FIRST_COLUMN[this.piecePosition] && this.pieceAlliance.isWhite()) ||
                    (BoardUtils.EIGHTH_COLUMN[this.piecePosition] && this.pieceAlliance.isBlack()))) {

                if(board.getTile(destinationCoordinate).isOccupied()) {
                    final Piece pieceOnDestination = board.getTile(destinationCoordinate).getPiece();
                    if(this.pieceAlliance != pieceOnDestination.getPieceAlliance()) {
                        // Pawn Promotion yet to be handled
                        legalMoves.add(new AttackMove(board, this, destinationCoordinate, pieceOnDestination));
                    }
                }
            }
        }

        return Collections.unmodifiableList(legalMoves);
    }

    @Override
    public String toString() {
        return PieceType.PAWN.toString();
    }

}
