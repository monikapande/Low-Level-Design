package org.example.TicTacToe.Game;

import org.example.TicTacToe.Enum.PlayerPiece;

public class Player {
    private int playerId;


    private String playerName;
    private PlayerPiece piece;

    public Player(int playerId, String playerName, PlayerPiece piece) {
        this.playerId = playerId;
        this.piece = piece;
        this.playerName = playerName;
    }

    public int getPlayerId() {
        return playerId;
    }

    public String getPlayerName() {
        return playerName;
    }

    public PlayerPiece getPiece() {
        return piece;
    }
}
