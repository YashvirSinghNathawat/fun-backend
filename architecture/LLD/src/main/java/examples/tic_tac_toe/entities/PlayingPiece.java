package examples.tic_tac_toe.entities;

import examples.tic_tac_toe.enums.PieceType;

public class PlayingPiece {
    private PieceType piecetype;

    public PieceType getPiecetype() {
        return piecetype;
    }

    public PlayingPiece(PieceType piecetype) {
        this.piecetype = piecetype;
    }
}
