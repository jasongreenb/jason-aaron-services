package com.example.AaronsSoloWork;

public class Board {

    public static final char EMPTY = '-';
    private static final int SIZE = 3;
    private char[][] board;
    public static final char PLAYER_X = 'X';
    public static final char PLAYER_O = 'O';



    public static void main(String[] args){

    }


    public boolean placeMark(int row, int col, char player){
        if(row < 0 || col < 0 || row >= board.length || col >= board[row].length ){
            throw new IllegalArgumentException("Coords out of Bounds");
        }
        if(board[row][col] != EMPTY){
            return false;
        }
        board[row][col] = player;
        return true;
    }




    public boolean isFull(){
        for(int i = 0; i < board.length; i++){
            for(int y = 0; y < board[i].length; y++){
                if (board[i][y] == EMPTY){
                    return false;
                }
            }
        }
        return true;
    }

    public Board(){
        board = new char[SIZE][SIZE];
        for(int i = 0; i < board.length; i++){
            for(int y = 0; y < board[i].length; y++){
                board[i][y] = EMPTY;
            }

        }



    }

    public boolean hasWon(char player){

        for (int i = 0; i < board.length; i++) {
            boolean rowWin = true;
            for (int y = 0; y < board[i].length; y++) {
                if (board[i][y] != player) {
                    rowWin = false;
                    break;
                }
            }
            if (rowWin) {
                return true;
            }
        }


        for(int col = 0; col < board[0].length; col++){
            boolean colWin = true;
            for(int row = 0; row < board.length; row++){
                if(board[row][col] != player){
                    colWin = false;
                    break;
                }
            } if (colWin) {
                return true;
            }
        }

        boolean mainDiagWin = true;
        boolean antiDiagWin = true;

        for(int i = 0; i < board.length; i++){
            if(board[i][i] != player){
                mainDiagWin = false;
            }
            if(board[i][board.length -1 - i] != player){
                antiDiagWin = false;
            }
        }
        if(mainDiagWin || antiDiagWin){
            return true;
        }
        return false;
    }

    public boolean isDraw(){
        if(!isFull()){
            return false;
        }
        return !hasWon(PLAYER_X) && !hasWon(PLAYER_O);
    }

    public void printBoard(){


        for (int i = 0; i < board.length; i++){
            for(int y = 0; y < board[i].length; y++){
                System.out.print(board[i][y] + " ");
            }
            System.out.println();
        }

    }

    public char getCell(int row, int col){

        if(row >= board.length || col >= board[row].length || row < 0 || col < 0){
            throw new IllegalArgumentException("Coords out of Bounds");
        }

        return board[row][col];
    }
}
