package org.example;

import org.example.ParkingLot.ParkingLotClient;
import org.example.TicTacToe.Game.TicTacToeGame;

public class Main {

    public static void main(String[] args) {
        //Parking Lot
        ParkingLotClient parkingLotClient = new ParkingLotClient();
        parkingLotClient.runParkingLot();

        //TicTacToe
        TicTacToeGame  game = new TicTacToeGame();
        game.initializeGame();
    }
}