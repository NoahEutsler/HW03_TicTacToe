import java.util.Scanner;
public class TicTacToe {
    private static final int ROW = 3;
    private static final int COL = 3;
    private static String board[][] = new String[ROW][COL];

    private static void clearBoard() {
        for (int r = 0; r < ROW; ) {
            for (int c = 0; c < COL; ) {
                board[r][c] = " ";
                c++;
            }
            r++;
        }
        return;
    }

    private static void display() {
        System.out.println(" " + board[0][0] + "| " + board[0][1] + "| " + board[0][2]);
        System.out.println("---------");
        System.out.println(" " + board[1][0] + "| " + board[1][1] + "| " + board[1][2]);
        System.out.println("---------");
        System.out.println(" " + board[2][0] + "| " + board[2][1] + "| " + board[2][2]);

    }

    private static boolean isValidMove(int upDown, int leftRight,String xo) {
        int storedUpDown = upDown - 1;
        int storedLeftRight = leftRight - 1;
        if (board[storedUpDown][storedLeftRight].equals(" ")) {
            board[storedUpDown][storedLeftRight] = xo;
            return true;
        } else {
            System.out.println("try again.");
            return false;
        }
    }

    private static boolean isColWin(String player) {
        if (board[0][0].equals(player) && board[1][0].equals(player) && board[2][0].equals(player)) {
            return true;
        } else if (board[0][1].equals(player) && board[1][1].equals(player) && board[2][1].equals(player)) {
            return true;
        } else if(board[0][2].equals(player) && board[1][2].equals(player) && board[2][2].equals(player)) {
            return true;
        } else {
            return false;
        }
    }// checks for a col win for specified player

    private static boolean isRowWin(String player) {
        if (board[0][0].equals(player) && board[0][1].equals(player) && board[0][2].equals(player)) {
            return true;
        } else if (board[1][0].equals(player) && board[1][1].equals(player) && board[1][2].equals(player)) {
            return true;
        } else if (board[2][0].equals(player) && board[2][1].equals(player) && board[2][2].equals(player)) {
            return true;
        } else {
            return false;
        }
    } // checks for a row win for the specified player

    private static boolean isDiagnalWin(String player) {
        if (board[0][0].equals(player) && board[1][1].equals(player) && board[2][2].equals(player)) {
            return true;
        } else if (board[2][0].equals(player) && board[1][1].equals(player) && board[0][2].equals(player)) {
            return true;
        } else {
            return false;
        }

    } // checks for a diagonal win for the specified player

    private static boolean isTie() {
        if (board[0][0].equals(" ") || board[0][1].equals(" ") || board[0][2].equals(" ") || board[1][0].equals(" ") || board[1][1].equals(" ") || board[1][2].equals(" ") || board[2][0].equals(" ") || board[2][1].equals(" ") || board[2][2].equals(" ")) {
            return false;
        } else {
            return true;
        }

    } // checks for a tie condition: all spaces on the board are filled OR there is an X and an O in every win vector (i.e. all possible 8 wins are blocked by having both and X and an O in them.)

    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);
        boolean playerXWin = false;
        boolean playerOWin = false;
        boolean playerXVal = false;
        boolean playerOVal = false;
        boolean goAgain = true;
        int rowX;
        int colX;
        int rowO = 0;
        int colO = 0;
        String x = "x";
        String o = "o";
        TicTacToe.clearBoard();
        TicTacToe.display();
        while(goAgain == true) {
            while (!playerXWin && !playerOWin && !isTie()) {
                while (!playerXVal && !isTie()) {
                    rowX = SafeInput.getRangedInt(in, "Enter what row you want to place in", 1, 3);
                    colX = SafeInput.getRangedInt(in, "Enter what column you want to place in", 1, 3);
                    playerXVal = isValidMove(rowX, colX, "x");
                }
                playerXVal = false;
                display();
                playerXWin = isColWin("x");
                if(!playerXWin) {
                    playerXWin = isRowWin("x");
                }
                if(!playerXWin){
                    playerXWin = isDiagnalWin("x");
                }
                if(!playerXWin && !isTie()) {
                    while (!playerOVal) {
                        rowO = SafeInput.getRangedInt(in, "Enter what row you want to place in", 1, 3);
                        colO = SafeInput.getRangedInt(in, "Enter what column you want to place in", 1, 3);
                        playerOVal = isValidMove(rowO,colO,"o");
                    }
                }
                playerOVal = false;
                display();
                    playerOWin = isColWin("o");
                if(!playerOWin) {
                    playerOWin = isRowWin("o");
                }
                if(!playerOWin){
                    playerOWin = isDiagnalWin("o");
                }
            }

            if(playerOWin){
                System.out.println("Player Two Wins!");
                goAgain = SafeInput.getYNConfirm(in, "Would you like to go again? (Y/N)");
            }
            else if(playerXWin){
                System.out.println("Player One Wins!");
                goAgain = SafeInput.getYNConfirm(in, "Would you like to go again? (Y/N)");
            }
            else {
                System.out.println("Tie.");
                goAgain = SafeInput.getYNConfirm(in, "Would you like to go again? (Y/N)");
            }
            clearBoard();
            playerXWin = false;
            playerOWin = false;
        }
    }
}
