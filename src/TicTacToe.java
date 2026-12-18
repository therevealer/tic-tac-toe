import java.util.Scanner;

public class TicTacToe {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char[][] board = new char[3][3];

        initBoard(board);
        char currentPlayer = 'X';
        boolean gameRunning = true;

        while (gameRunning) {
            //row
            System.out.print("Player " + currentPlayer + ", enter row (0, 1 or 2): ");
            int row = input.nextInt();

            if (row == -1) {
                break;
            }

            //column
            System.out.print("Player " + currentPlayer + ", enter col (0, 1 or 2): ");
            int col = input.nextInt();

            //isValid?
            if (isValidMove(board, row, col)){
                placeMark(board, row, col, currentPlayer);
                printBoard(board);
                if (checkWin(board, currentPlayer)) {
                    System.out.println("Player " + currentPlayer + " wins!");
                    gameRunning = false;
                }
                if (currentPlayer == 'X') {
                    currentPlayer = 'O';
                } else {
                    currentPlayer = 'X';
                }
            } else {
                System.out.println("Invalid move. Try again.");
            }
        }

    }

    public static void initBoard(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = '-';
            }
        }
    }

    public static void printBoard(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j]);
            }
            System.out.println();
        }
    }

    public static void placeMark(char[][] board, int row, int col, char mark) {
            board[row][col] = mark;
    }

    public static boolean isValidMove(char[][] board, int row, int col) {
        if (row >= 0 && row <= 2 && col >= 0 && col <= 2 && board[row][col] == '-') {
            return true;
        } else  {
            return false;
        }
    }

    public static boolean checkWin(char[][] board, char player) {
        if(board[0][0] == player && board[0][1] == player && board[0][2] == player) {
            return true;
        }
        if(board[1][0] == player && board[1][1] == player && board[1][2] == player) {
            return true;
        }
        if(board[2][0] == player && board[2][1] == player && board[2][2] == player) {
            return true;
        }
        if(board[0][0] == player && board[1][0] == player && board[2][0] == player) {
            return true;
        }
        if(board[0][1] == player && board[1][1] == player && board[2][1] == player) {
            return true;
        }
        if(board[0][2] == player && board[1][2] == player && board[2][2] == player) {
            return true;
        }
        if(board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            return true;
        }
        if(board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            return true;
        }


        return false;
    }



}
