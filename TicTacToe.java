import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
        };
        char currentPlayer = 'X';
        int row, col;
        boolean gameWon = false;

        System.out.println("Welcome to Tic-Tac-Toe!");

        while (!gameWon) {
            printBoard(board);
            System.out.println("Player " + currentPlayer + "'s turn.");
            System.out.print("Enter row (1, 2, 3): ");
            row = scanner.nextInt() - 1; // convert to 0-based index
            System.out.print("Enter column (1, 2, 3): ");
            col = scanner.nextInt() - 1; // convert to 0-based index

            if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ') {
                board[row][col] = currentPlayer;
                gameWon = checkWinner(board, currentPlayer);

                if (!gameWon) {
                    currentPlayer = (currentPlayer == 'X') ? 'O' : 'X'; // Switch player
                } else {
                    printBoard(board);
                    System.out.println("Player " + currentPlayer + " wins!");
                }
            } else {
                System.out.println("Invalid move. Try again.");
            }
        }

        scanner.close();
    }

    public static void printBoard(char[][] board) {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.println(board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            if (i < 2) {
                System.out.println("--+---+--");
            }
        }
        System.out.println();
    }

    public static boolean checkWinner(char[][] board, char player) {
        // Check rows and columns
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == player && board[i][1] == player && board[i][2] == player) ||
                (board[0][i] == player && board[1][i] == player && board[2][i] == player)) {
                return true;
            }
        }
        // Check diagonals
        if ((board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
            (board[0][2] == player && board[1][1] == player && board[2][0] == player)) {
            return true;
        }
        return false;
    }
}
