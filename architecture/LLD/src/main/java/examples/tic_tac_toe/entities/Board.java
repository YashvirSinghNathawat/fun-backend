package examples.tic_tac_toe.entities;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Board {
    private final PlayingPiece[][] grid;
    private final int size;
    record Pair(int first, int second) {}

    public Board(int size) {
        this.size = size;
        this.grid = new PlayingPiece[size][size];
    }

    public boolean addPiece(int row, int col, PlayingPiece piece) {
        if (grid[row][col] != null) {
            return false;
        }
        grid[row][col] = piece;
        return true;
    }

    public boolean getFreeCells() {
        List<Pair> freeCells = new ArrayList<>();
        for (int i = 0; i < size; i++ ) {
            for (int j = 0; j < size ; j++) {
                if (grid[i][j] == null) {
                    freeCells.add(new Pair(i, j));
                }
            }
        }
        return !freeCells.isEmpty();
    }

    public void printBoard() {
        for (int i = 0; i < size; i++ ) {
            for (int j = 0; j < size ; j++) {
                if (grid[i][j] == null) {
                    System.out.print("_");
                } else {
                    System.out.print(grid[i][j].getPiecetype().name());
                }
                System.out.print(" | ");
            }
            System.out.println("");
        }
    }

//    NQueens - Can be solved in O(1) = TODO
    public boolean checkForWinner(int row, int col, PlayingPiece piece) {
        boolean rowMatch = true;
        boolean colMatch = true;
        boolean diagonalMatch = true;
        boolean antiDiagonalMatch = true;

        for (int i = 0; i < size ; i++) {
            if (grid[row][i] != piece) rowMatch = false;
            if (grid[i][col] != piece) colMatch = false;
            if (grid[i][size - i - 1] != piece) diagonalMatch = false;
            if (grid[size-i-1][i] != piece) antiDiagonalMatch = false;
        }

        return rowMatch || colMatch || diagonalMatch || antiDiagonalMatch;
    }

}
