package com.example.AaronsSoloWork;
import java.util.InputMismatchException;

import java.util.Scanner;


public class TicTacToeGame {
    private Board board;
    private char currentPlayer;
    private Scanner scanner;

    public TicTacToeGame(){
        board = new Board();
        currentPlayer = Board.PLAYER_X;
        this.scanner = new Scanner(System.in);
    }


    public static void main(String[] args){
        TicTacToeGame game = new TicTacToeGame();
        game.play();

    }
    public void play(){
        boolean gameOver = false;

        while(!gameOver){
            board.printBoard();
            System.out.println("Player " + currentPlayer + "'s turn. Enter a Row and Column 0-2:");
            int row;
            int col;


            try{
                row = scanner.nextInt();
                col = scanner.nextInt();
            } catch(InputMismatchException e){
                System.out.println("Invalid input. Enter two numbers from 0 - 2");
                scanner.nextLine();
                continue;
            }
            boolean placed;
            try {
                placed = board.placeMark(row, col, currentPlayer);
            } catch(IllegalArgumentException e){
                System.out.println("Row and Column must both be 0, 1, or 2");
                continue;
            }
            if (!placed){
                System.out.println("That spot is already taken. Try again with a new spot");
                continue;
            }

            if(board.hasWon(currentPlayer)){
                board.printBoard();
                System.out.println("THE WINNER IS: " + currentPlayer);
                gameOver = true;
            } else if(board.isDraw()){
                board.printBoard();
                System.out.println("THE RESULT IS A DRAW");
                gameOver = true;
            } else {
                currentPlayer = (currentPlayer == Board.PLAYER_X) ? Board.PLAYER_O : Board.PLAYER_X;
            }
        }

    }

}