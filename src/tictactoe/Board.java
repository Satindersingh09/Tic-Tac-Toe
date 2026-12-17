
package tictactoe;

public class Board{
    char[][] board = new char[3][3];
    // constructor for board class
    public Board(){
        resetBoard();
    }

    // Clear the board
    public void resetBoard() {
        for (int i = 0; i < 3; i++) {
         for (int j = 0; j < 3; j++) {
          board[i][j] = ' ';
            }
        }
    }

    // Place X or O
    public boolean placeMark(int row, int col, char mark){
        if (board[row][col] == ' ') {
        board[row][col] = mark;
            return true;
        }

        return false;
    }
    // Get the mark
    public char getMark(int row, int col) {
        return board[row][col];

    }

    // Check winner
    public char checkWinner() {
        // Check rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' &&
                board[i][0] == board[i][1] &&
            board[i][1] == board[i][2]) {
                return board[i][0];
            }
        }

        // Check columns
        for (int i = 0; i < 3; i++) {
            if (board[0][i] != ' ' &&
               board[0][i] == board[1][i] &&
                board[1][i] == board[2][i]) {
                return board[0][i];
            }
        }

        // Check first diagonal
        if (board[0][0] != ' ' &&
        board[0][0] == board[1][1] &&
           board[1][1] == board[2][2]){
            return board[0][0];
        }

        // Check second diagonal
        if (board[0][2] != ' ' &&
            board[0][2] == board[1][1] &&
            board[1][1] == board[2][0]){

            return board[0][2];
        }

        return ' ';
    }

    // Check if board is full
    public boolean isFull() {

        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++) {
            if (board[i][j] == ' '){
                return false;
                }
            }
        }
        return true;
    }
}
