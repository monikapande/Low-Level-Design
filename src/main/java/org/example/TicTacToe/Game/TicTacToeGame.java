package org.example.TicTacToe.Game;

import org.example.TicTacToe.Enum.PlayerPiece;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;

public class TicTacToeGame {
    private Deque<Player> playes = new LinkedList<>();
    private Board board;
    Player winner;

    public void initializeGame() {
        board = new Board(3);
        Player player1 = new Player(1,"Player1", PlayerPiece.X);
        Player player2 = new Player(2,"Player2" , PlayerPiece.O);
        playes.addLast(player1);
        playes.addLast(player2);
        startGame();

    }

    private void startGame() {
        Boolean isWinner = false;
        while(!isWinner){
            Player player = playes.getFirst();
            printBoard(board.board);
            System.out.println(player.getPlayerName() + " Please select row and column");
            Scanner inputScanner = new Scanner(System.in);
            String s = inputScanner.nextLine();
            String[] values = s.split(",");
            int inputRow = Integer.valueOf(values[0]);
            int inputColumn = Integer.valueOf(values[1]);
            if(isBoardFull(board)){
                System.out.println("Game is Tie");
                return;
            }
            Boolean isPossible = board.addPiece(inputRow,inputColumn,player.getPiece());
            if(!isPossible){
                continue;
            }
            if(isWinner(board,inputRow,inputColumn,player)){
                System.out.println(player.getPlayerName() + " Wins the game");
                return;
            }
            playes.removeFirst();
            playes.addLast(player);
        }
    }

    private void printBoard(PlayerPiece[][] board) {
        for(int i = 0 ; i < board.length ; i++){
            System.out.println("   ");
            for(int j = 0 ; j < board.length ; j++){
                if(board[i][j] == null)
                    System.out.print("  |");
                else
                    System.out.print(board[i][j]+" |");
            }

        }
    }

    private Boolean isWinner(Board board, int inputRow, int inputColumn, Player player) {
        PlayerPiece[][] playingBoard = board.board;
        Boolean isRow = true , isColumn = true , isDiagonal = false , isAntiDiagonal = false;
        for(int i = 0 ; i < board.size ; i++){
            if(playingBoard[i][inputColumn] == null || playingBoard[i][inputColumn] != player.getPiece()){
                isRow = false;
                break;
            }
        }

        for(int i = 0 ; i < board.size ; i++){
            if(playingBoard[inputRow][i] == null || playingBoard[inputRow][i] != player.getPiece()){
                isColumn = false;
                break;
            }
        }

        for (int i = 0, j = 0; i < board.size; i++, j++) {
            if (playingBoard[i][j] == null || playingBoard[i][j] != player.getPiece()) {
                isDiagonal = false;
                break;
            }
        }

        // Check Anti-Diagonally
        for (int i = 0, j = board.size - 1; i < board.size; i++, j--) {
            if (playingBoard[i][j] == null || playingBoard[i][j] != player.getPiece()) {
                isAntiDiagonal = false;
                break;
            }
        }
        return isRow || isColumn || isDiagonal || isAntiDiagonal;


    }

    private boolean isBoardFull(Board board) {
        for (int i = 0 ; i < board.size ; i++){
            for(int j = 0 ; j < board.size ; j++){
                if(board.board[i][j] == null){
                    return false;
                }
            }
        }
        return true;
    }


}
