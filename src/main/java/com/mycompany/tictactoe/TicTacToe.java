package com.mycompany.tictactoe;

import java.util.Scanner;
public class TicTacToe {
    

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        char[][] board = {
                {'1','2','3'},
                {'4','5','6'},
                {'7','8','9'}
        };

        char player = 'X';

        for(int i = 0; i < 9; i++) {

            // print board
            for(int r = 0; r < 3; r++) {
                for(int c = 0; c < 3; c++) {
                    System.out.print(board[r][c] + " ");
                }
                System.out.println();
            }

            System.out.print("Player " + player + " choose position (1-9): ");
            int pos = sc.nextInt();

            int row = (pos - 1) / 3;
            int col = (pos - 1) % 3;

            if(board[row][col] == 'X' || board[row][col] == 'O'){
                System.out.println("Spot taken! Try again.");
                i--;
                continue;
            }

            board[row][col] = player;
            // check win
            if(
                (board[0][0]==player && board[0][1]==player && board[0][2]==player) ||
                (board[1][0]==player && board[1][1]==player && board[1][2]==player) ||
                (board[2][0]==player && board[2][1]==player && board[2][2]==player) ||
                (board[0][0]==player && board[1][0]==player && board[2][0]==player) ||
                (board[0][1]==player && board[1][1]==player && board[2][1]==player) ||
                (board[0][2]==player && board[1][2]==player && board[2][2]==player) ||
                (board[0][0]==player && board[1][1]==player && board[2][2]==player) ||
                (board[0][2]==player && board[1][1]==player && board[2][0]==player)
            ){
                System.out.println("Player " + player + " wins!");
                break;
            }


            if(player == 'X')
                player = 'O';
            else
                player = 'X';
        }

        System.out.println("Game Over");
        sc.close();
        
    }
}
