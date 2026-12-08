package examples.snake_ladder.entities;

import java.util.Random;

public class Dice {
    int count;
    int min;
    int max;

    public Dice(int count, int min, int max) {
        this.count = count;
        this.min = min;
        this.max = max;
    }

    public int rollDice() {
        int sum = 0;
        Random random = new Random();
        for (int i = 0; i < count; i++ ) {
            sum += random.nextInt(min, max + 1);
        }
        return sum;
    }
}
