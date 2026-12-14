import java.util.Scanner;

public class TicTacToe {

    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String[][] board = new String[ROWS][COLS];

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        boolean playAgain;

        System.out.println("Welcome to Tic Tac Toe!");

        do {
            // Start a new game
            clearBoard();

            String player = "X";
            int moveCount = 0;
            boolean gameOver = false;

            // Continue until someone wins or the game ties
            while (!gameOver) {

                display();

                System.out.println("\nPlayer " + player + "'s turn!");

                int row;
                int col;

                // Get a valid move
                do {
                    row = SafeInput.getRangedInt(
                            in, 1, ROWS, "Enter row (1-3)"
                    ) - 1;

                    col = SafeInput.getRangedInt(
                            in, 1, COLS, "Enter column (1-3)"
                    ) - 1;

                    if (!isValidMove(row, col)) {
                        System.out.println(
                                "Invalid move! That space is already taken."
                        );
                    }

                } while (!isValidMove(row, col));

                // Record the move
                board[row][col] = player;
                moveCount++;

                // Check for a winner
                if (moveCount >= 5 && isWin(player)) {
                    display();
                    System.out.println("\nPlayer " + player + " wins!");
                    gameOver = true;
                }

                // Check for a tie
                else if (isTie()) {
                    display();
                    System.out.println("\nIt's a tie!");
                    gameOver = true;
                }

                // Switch players
                else {
                    if (player.equals("X")) {
                        player = "O";
                    }
                    else {
                        player = "X";
                    }
                }
            }

            // Ask to play again
            playAgain = SafeInput.getYNConfirm(
                    in, "Would you like to play again?"
            );

        } while (playAgain);

        System.out.println("\nThanks for playing Tic Tac Toe!");

        in.close();
    }

    // Clear the board
    private static void clearBoard() {

        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                board[row][col] = " ";
            }
        }
    }

    // Display the board
    private static void display() {

        System.out.println("\n    1   2   3");

        for (int row = 0; row < ROWS; row++) {

            System.out.print((row + 1) + " ");

            for (int col = 0; col < COLS; col++) {

                System.out.print(" " + board[row][col] + " ");

                if (col < COLS - 1) {
                    System.out.print("|");
                }
            }

            System.out.println();

            if (row < ROWS - 1) {
                System.out.println("  ---+---+---");
            }
        }
    }

    // Check if a move is valid
    private static boolean isValidMove(int row, int col) {

        return row >= 0 && row < ROWS &&
                col >= 0 && col < COLS &&
                board[row][col].equals(" ");
    }

    // Check for any winning condition
    private static boolean isWin(String player) {

        return isRowWin(player) ||
                isColWin(player) ||
                isDiagnalWin(player);
    }

    // Check rows for a win
    private static boolean isRowWin(String player) {

        for (int row = 0; row < ROWS; row++) {

            boolean win = true;

            for (int col = 0; col < COLS; col++) {

                if (!board[row][col].equals(player)) {
                    win = false;
                }
            }

            if (win) {
                return true;
            }
        }

        return false;
    }

    // Check columns for a win
    private static boolean isColWin(String player) {

        for (int col = 0; col < COLS; col++) {

            boolean win = true;

            for (int row = 0; row < ROWS; row++) {

                if (!board[row][col].equals(player)) {
                    win = false;
                }
            }

            if (win) {
                return true;
            }
        }

        return false;
    }

    // Check diagonals for a win
    private static boolean isDiagnalWin(String player) {

        boolean diagonal1 = true;
        boolean diagonal2 = true;

        for (int i = 0; i < ROWS; i++) {

            if (!board[i][i].equals(player)) {
                diagonal1 = false;
            }

            if (!board[i][COLS - 1 - i].equals(player)) {
                diagonal2 = false;
            }
        }

        return diagonal1 || diagonal2;
    }

    // Check for a tie
    private static boolean isTie() {

        // Check whether all spaces are filled
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {

                if (board[row][col].equals(" ")) {
                    return false;
                }
            }
        }

        return true;
    }
}
