package examples.snake_ladder.entities;

import java.util.Random;

public class Board {
    private Cell[][] cells;
    private int size;


    public Board(int size, int numberSnakes, int numberLadders) {
        initializeBoard(size);
        addSnakesLadder(numberSnakes, numberLadders);
    }

    private void initializeBoard(int size) {
        this.size = size;
        cells = new Cell[size][size];
        for (int i = 0;i < size ; i++) {
            for (int j=0;j < size; j++) {
                cells[i][j] = new Cell();
            }
        }
    }

    public int getSize() {
        return size;
    }

    private void addSnakesLadder(int numberSnakes, int numberLadders) {
        Random random = new Random();
        while (numberSnakes > 0) {
            int snakeHead = random.nextInt(1 , size * size - 1);
            int snakeTail = random.nextInt(1 , size * size - 1);
            if (snakeTail >= snakeHead) {
                continue;
            }
            Jump jump = new Jump(snakeHead, snakeTail);
            Cell cell = getCell(snakeHead);
            cell.setJump(jump);
            numberSnakes--;
        }

        while (numberLadders > 0) {
            int ladderStart = random.nextInt(1 , size * size - 1);
            int ladderEnd = random.nextInt(1 , size * size - 1);
            if (ladderStart >= ladderEnd) {
                continue;
            }
            Jump jump = new Jump(ladderStart, ladderEnd);
            Cell cell = getCell(ladderStart);
            cell.setJump(jump);
            numberLadders--;
        }
    }

    public Cell getCell(int pos) {
        return cells[pos/size][pos%size];
    }
}
