package examples.snake_ladder.entities;

import java.util.Deque;
import java.util.LinkedList;

public class Game {
    private Board board;
    private Deque<Player> players;
    private Dice dice;
    private Player winner;

    public Game(int size) {
        initliazeGame(size);
    }

    private void initliazeGame(int size) {
        board = new Board(10, 5, 4);
        dice = new Dice(1, 1 ,6);
        winner = null;
        addPlayers();
    }

    private void addPlayers() {
        Player player1 = new Player("Player-1", 0);
        Player player2 = new Player("Player-2", 0);
        Player player3 = new Player("Player-3", 0);
        players = new LinkedList<>();
        players.add(player1);
        players.add(player2);
        players.add(player3);
    }

    private int checkJump(int currentPos, int diceTotal) {
        int newPos = currentPos + diceTotal;
        if (newPos >= board.getSize()*board.getSize()) {
            return currentPos;
        }
        Jump newJump = board.getCell(newPos).getJump();
        if (newJump != null) {
            String jumpBy = (newJump.start < newJump.end) ? "Ladder" : "Snake";
            System.out.println("[+] Jump done by: " + jumpBy);
            return newJump.end;
        }
        return newPos;
    }

    private Player getCurrentPlayer() {
        Player player = players.removeFirst();
        players.addLast(player);
        return player;
    }

    private boolean checkWinner(Player player) {
        return player.getPosition() == (board.getSize() * board.getSize()-1);
    }

    public void playGame() {
        int count = 0;
        while (winner == null) {
            count++;
            System.out.println("--------------------Round "+ count + " Begins-------------------");
            Player currentPlayer = getCurrentPlayer();
            int currentPos = currentPlayer.getPosition();
            System.out.println("Player turn:" + currentPlayer.getName() + " current position is: " + currentPos);

            // Roll Dice
            int diceTotal = dice.rollDice();
            System.out.println("Dice Total Sum : " + diceTotal);
            int newPos = checkJump(currentPos, diceTotal);
            currentPlayer.setPosition(newPos);

            System.out.println("Player turn:" + currentPos + " new Position is: " + newPos);
            if (checkWinner(currentPlayer)) {
                winner = currentPlayer;
                break;
            }
            System.out.println();
        }
        if (winner!=null) {
            System.out.println("\n===> The Winner is: " + winner.getName());
        }
    }

}
