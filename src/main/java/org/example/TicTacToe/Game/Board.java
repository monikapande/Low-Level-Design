package org.example.TicTacToe.Game;

import org.example.TicTacToe.Enum.PlayerPiece;

public class Board {
    int size;
     PlayerPiece [][] board;

    public Board(int size) {
        this.size = size;
        board = new PlayerPiece[size][size];
    }
    public Boolean addPiece(int r , int c , PlayerPiece piece){
        if(r >= size || c >= size || r < 0 || c < 0 || board[r][c] != null){
            System.out.println("Invalid row or column, Please try again....");
            return false;
        }
        board[r][c]=piece;
        return true;
    }
}
