package examples.tic_tac_toe.entities;

public class Player {
    private String name;

    public Player(String name, PlayingPiece piece) {
        this.name = name;
        this.piece = piece;
    }

    public PlayingPiece getPiece() {
        return piece;
    }

    public String getName() {
        return name;
    }

    private PlayingPiece piece;
}
