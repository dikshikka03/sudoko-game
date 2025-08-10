import java.util.Random;
import java.util.Scanner;

public class Sudoku {
    static final int SIZE = 9;
    static final int EMPTY = 0;
    int[][] board = new int[SIZE][SIZE];
    boolean[][] fixed = new boolean[SIZE][SIZE];

    public static void main(String[] args) {
        Sudoku game = new Sudoku();
        game.generateBoard(40); // remove 40 cells for difficulty
        game.play();
    }

    boolean fillBoard(int row, int col) {
        if (row == SIZE) return true;
        int nextRow = (col == SIZE - 1) ? row + 1 : row;
        int nextCol = (col + 1) % SIZE;
        int[] nums = getShuffledNumbers();
        for (int num : nums) {
            if (isSafe(row, col, num)) {
                board[row][col] = num;
                if (fillBoard(nextRow, nextCol)) return true;
                board[row][col] = EMPTY;
            }
        }
        return false;
    }

    void generateBoard(int emptyCells) {
        fillBoard(0, 0);
        Random rand = new Random();
        while (emptyCells > 0) {
            int r = rand.nextInt(SIZE);
            int c = rand.nextInt(SIZE);
            if (board[r][c] != EMPTY) {
                board[r][c] = EMPTY;
                emptyCells--;
            }
        }
   
        for (int r = 0; r < SIZE; r++)
            for (int c = 0; c < SIZE; c++)
                fixed[r][c] = (board[r][c] != EMPTY);
    }

  
    boolean isSafe(int row, int col, int num) {
        for (int i = 0; i < SIZE; i++)
            if (board[row][i] == num || board[i][col] == num) return false;
        int sr = row - row % 3, sc = col - col % 3;
        for (int r = sr; r < sr + 3; r++)
            for (int c = sc; c < sc + 3; c++)
                if (board[r][c] == num) return false;
        return true;
    }

 
    static int[] getShuffledNumbers() {
        int[] nums = new int[SIZE];
        for (int i = 0; i < SIZE; i++) nums[i] = i + 1;
        Random rand = new Random();
        for (int i = SIZE - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
        return nums;
    }

 
    void printBoard() {
        for (int r = 0; r < SIZE; r++) {
            if (r % 3 == 0 && r != 0) System.out.println("------+-------+------");
            for (int c = 0; c < SIZE; c++) {
                if (c % 3 == 0 && c != 0) System.out.print("| ");
                System.out.print((board[r][c] == EMPTY ? "." : board[r][c]) + " ");
            }
            System.out.println();
        }
    }

    void play() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            printBoard();
            System.out.println("Enter row col value (1-9), or 0 0 0 to quit:");
            int r = sc.nextInt() - 1;
            int c = sc.nextInt() - 1;
            int num = sc.nextInt();
            if (r == -1 && c == -1 && num == 0) break;
            if (!fixed[r][c] && isSafe(r, c, num)) {
                board[r][c] = num;
            } else {
                System.out.println("Invalid move!");
            }
        }
        sc.close();
    }
}

