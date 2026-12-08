package examples.snake_ladder;

import examples.snake_ladder.entities.Game;

public class SnakeLadderGame {
    public static void main(String[] args) {
        Game game = new Game(10);
        game.playGame();
    }
}
