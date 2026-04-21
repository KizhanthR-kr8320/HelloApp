/*
 * TicTacToe
 * UC1: Initializes and displays an empty Tic-Tac-Toe board in a proper
 * grid format. This use case introduces 2D arrays, nested loops,
 * and formatted console output.
 */

public class TicTacToe {

    static char[][] board = new char[3][3];

    /*
     * Entry point of the program. It initializes the board and prints
     * the empty grid on the console.
     */
    public static void main(String[] args) {
        initializeBoard();
        printBoard();
    }

    /*
     * Initializes the 3x3 board by filling each cell with '-'
     * to indicate an empty position.
     */
    static void initializeBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = '-';
            }
        }
    }

    /*
     * Prints the Tic-Tac-Toe board using proper formatting
     * so the grid structure is clearly visible.
     */
    static void printBoard() {
        System.out.println("Tic-Tac-Toe Board:");

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col]);

                // Add separator between columns
                if (col < 2) {
                    System.out.print(" | ");
                }
            }
            System.out.println();

            // Add separator between rows
            if (row < 2) {
                System.out.println("--+---+--");
            }
        }
    }
}
