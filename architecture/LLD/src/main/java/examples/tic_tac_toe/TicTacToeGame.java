package examples.tic_tac_toe;

import examples.tic_tac_toe.entities.Board;
import examples.tic_tac_toe.entities.Player;
import examples.tic_tac_toe.entities.PlayingPieceO;
import examples.tic_tac_toe.entities.PlayingPieceX;
import examples.tic_tac_toe.enums.GameStatus;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;

public class TicTacToeGame {
    private final Board board;
    Deque<Player> players;
    Player winner;

    public TicTacToeGame(int size) {
        this.board = new Board(size);
        Player playerX = new Player("Yash", new PlayingPieceX());
        Player playerO = new Player("Abhay", new PlayingPieceO());
        players = new LinkedList<>();
        players.add(playerO);
        players.add(playerX);
    }

    public GameStatus startGame() {
        boolean noWinner = true;
        while (noWinner) {
            Player currentPlayer = players.removeFirst();

            board.printBoard();
            boolean isThereFreeCell = board.getFreeCells();
            if (!isThereFreeCell) {
                noWinner = false;
                continue;
            }

            // Read User Input
            System.out.print("Player : " + currentPlayer.getName() + " - Please enter row, column: ");
            Scanner sc = new Scanner(System.in);
            String s = sc.nextLine();
            String[] values = s.split(",");
            int row = Integer.parseInt(values[0]);
            int col = Integer.parseInt(values[1]);

            boolean isValidMove = board.addPiece(row, col, currentPlayer.getPiece());
            if (!isValidMove) {
                System.out.println("Incorrect position chosen, try again!");
                players.addFirst(currentPlayer);
                continue;
            }
            players.addLast(currentPlayer);

            boolean isWinner = board.checkForWinner(row, col, currentPlayer.getPiece());
            if (isWinner) {
                board.printBoard();
                winner = currentPlayer;
                return GameStatus.WIN;
            }
        }
        return GameStatus.DRAW;
    }

    public static void main(String[] args) {
        TicTacToeGame game = new TicTacToeGame(3);
        GameStatus gs = game.startGame();
        switch (gs) {
            case DRAW:
                System.out.println("Game is Tied");
                break;
            case WIN:
                System.out.println("Player : " + game.winner.getName() + " won the game!!");
        }
    }
}
