import java.util.Scanner;

public class Sudoku {
    private static final int SIZE = 9;
    private static int[][] board = {
        {5, 3, 0, 0, 7, 0, 0, 0, 0},
        {6, 0, 0, 1, 9, 5, 0, 0, 0},
        {0, 9, 8, 0, 0, 0, 0, 6, 0},
        {8, 0, 0, 0, 6, 0, 0, 0, 3},
        {4, 0, 0, 8, 0, 3, 0, 0, 1},
        {7, 0, 0, 0, 2, 0, 0, 0, 6},
        {0, 6, 0, 0, 0, 0, 2, 8, 0},
        {0, 0, 0, 4, 1, 9, 0, 0, 5},
        {0, 0, 0, 0, 8, 0, 0, 7, 9}
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            printBoard();
            System.out.println("Digite a linha (1-9), coluna (1-9) e número (1-9), separados por espaço:");
            int row = scanner.nextInt() - 1;
            int col = scanner.nextInt() - 1;
            int num = scanner.nextInt();

            if (row < 0 || row >= SIZE || col < 0 || col >= SIZE || num < 1 || num > 9) {
                System.out.println("Entrada inválida. Tente novamente.");
                continue;
            }

            if (board[row][col] != 0) {
                System.out.println("Essa célula já está preenchida. Tente outra.");
                continue;
            }

            if (isValidMove(row, col, num)) {
                board[row][col] = num;
                if (isBoardFull()) {
                    System.out.println("Parabéns! Você completou o Sudoku!");
                    printBoard();
                    break;
                }
            } else {
                System.out.println("Jogada inválida de acordo com as regras do Sudoku.");
            }
        }
        scanner.close();
    }

    public static void printBoard() {
        System.out.println("------------- Sudoku -------------");
        for (int i = 0; i < SIZE; i++) {
            if (i % 3 == 0 && i != 0) {
                System.out.println("-----------+-----------+-----------");
            }
            for (int j = 0; j < SIZE; j++) {
                if (j % 3 == 0 && j != 0) System.out.print(" | ");
                System.out.print(" " + (board[i][j] == 0 ? "." : board[i][j]) + " ");
            }
            System.out.println();
        }
        System.out.println("----------------------------------");
    }

    public static boolean isValidMove(int row, int col, int num) {
        // Verifica linha e coluna
        for (int i = 0; i < SIZE; i++) {
            if (board[row][i] == num || board[i][col] == num)
                return false;
        }

        // Verifica bloco 3x3
        int boxRowStart = row - row % 3;
        int boxColStart = col - col % 3;

        for (int i = boxRowStart; i < boxRowStart + 3; i++) {
            for (int j = boxColStart; j < boxColStart + 3; j++) {
                if (board[i][j] == num)
                    return false;
            }
        }
        return true;
    }

    public static boolean isBoardFull() {
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++)
                if (board[i][j] == 0)
                    return false;
        return true;
    }
}
