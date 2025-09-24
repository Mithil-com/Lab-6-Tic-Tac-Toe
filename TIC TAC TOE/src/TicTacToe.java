//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class TicTacToe {
    static String[][] board = {
            {" ", " ", " "},
            {" ", " ", " "},
            {" ", " ", " "}
    };
    public static void main(String[] args) {
   Scanner scanner = new Scanner(System.in);
   String currentPlayer = "X";
  int moves = 0;

        while (true) {
      printBoard();
    System.out.println("Player " + currentPlayer + ", enter row (0-2): ");
     int row = scanner.nextInt();
      System.out.println("Enter column (0-2): ");
     int col = scanner.nextInt();

            if (!board[row][col].equals(" ")) {
       System.out.println("Spot already taken. Try again.");
         continue;
            }

   board[row][col] = currentPlayer;
      moves++;

            if (checkWin(currentPlayer)) {
       printBoard();
       System.out.println("Player " + currentPlayer + " wins!");
      break;
            } else if (moves == 9) {
    printBoard();
      System.out.println("It's a draw!");
    break;
    }

  currentPlayer = currentPlayer.equals("X") ? "O" : "X";
        }

        scanner.close();
    }

    static void printBoard() {
 System.out.println("Board:");
  for (String[] row : board) {
    System.out.println(String.join(" | ", row));
   System.out.println("---------");
        }
    }

    static boolean checkWin(String player) {

  for (int i = 0; i < 3; i++) {
       if (board[i][0].equals(player) && board[i][1].equals(player) && board[i][2].equals(player)) return true;
    if (board[0][i].equals(player) && board[1][i].equals(player) && board[2][i].equals(player)) return true;
   }

   if (board[0][0].equals(player) && board[1][1].equals(player) && board[2][2].equals(player)) return true;
        if (board[0][2].equals(player) && board[1][1].equals(player) && board[2][0].equals(player)) return true;

  return false;
    }
}
