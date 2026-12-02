package com.concepts.lldquestions.tictactoe;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import java.util.Scanner;

// ===== TYPES ====
enum PlayerSignType {
    X("X"),
    O("O"),
    Y("Y"),
    Z("Z");

    private final String lablString;

    PlayerSignType(String lableString) {
        this.lablString = lableString;
    }

    @Override
    public String toString() {
        return this.lablString;
    }
}

// ==== SIGN ====
abstract class PlayerSign {
    protected PlayerSignType playerSignType;

    protected PlayerSign(PlayerSignType playerSignType) {
        this.playerSignType = playerSignType;
    }

    public PlayerSignType getSignType() {
        return this.playerSignType;
    }
}

class PlayerSignX extends PlayerSign {
    PlayerSignX() {
        super(PlayerSignType.X);
    }
}

class PlayerSignY extends PlayerSign {
    PlayerSignY() {
        super(PlayerSignType.Y);
    }
}

class PlayerSignO extends PlayerSign {
    PlayerSignO() {
        super(PlayerSignType.O);
    }
}

class PlayerSignZ extends PlayerSign {
    PlayerSignZ() {
        super(PlayerSignType.Z);
    }
}

// ==== PLAYER ====
abstract class Player {
    String playerName;
    PlayerSign playerSign;

    protected Player(String playerName, PlayerSign playerSign) {
        this.playerName = playerName;
        this.playerSign = playerSign;
    }

    public String getPlayerName() {
        return this.playerName;
    }

    public PlayerSign getPlayerSign() {
        return this.playerSign;
    }
}

class Player1 extends Player {
    public Player1(String playerName, PlayerSign playerSign) {
        super(playerName, playerSign);
    }
}

class Player2 extends Player {
    public Player2(String playerName, PlayerSign playerSign) {
        super(playerName, playerSign);
    }
}

// ==== BOARD PIECE ====
class BoardPiece {
    Player player;

    public BoardPiece(Player player) {
        this.player = player;
    }
}

// ==== BOARD ====
enum BoardState {
    SET,
    ACTIVE,
    DRAW,
    WIN
}

class Board {
    BoardPiece[][] boardPieceState;
    int boardSize;
    Queue<Player> playingPlayers;
    BoardState boardState;
    private final Scanner scanner = new Scanner(System.in);

    public Board(int boardSize, Player[] playingPlayers) {
        this.boardSize = boardSize;
        this.playingPlayers = new ArrayDeque<>(Arrays.asList(playingPlayers));


        // Set State
        this.boardState = BoardState.SET;
        this.boardPieceState = new BoardPiece[boardSize][boardSize];
    }

    public void start() {

        while (boardState != BoardState.DRAW && boardState != BoardState.WIN) {
            Player activePlayer = playingPlayers.remove();

            // Display Board
            dispBoard();

            int[] activePlayerInput = takeInput(activePlayer);
            markPlayerPosition(activePlayer, activePlayerInput[0], activePlayerInput[1]);

            BoardState currState = gameLogic(activePlayer);
            if (currState == BoardState.DRAW) {
                dispBoard();
                System.out.println("\nGAME DRAW !!!\n");
                boardState = currState;
            }

            if (currState == BoardState.WIN) {
                dispBoard();
                System.out.println("\n" + activePlayer.playerName + " WIN !!!" + "\n");
                boardState = currState;
            }

            playingPlayers.add(activePlayer);
        }
    }

    private boolean markPlayerPosition(Player actiPlayer, int row, int col) {
        BoardPiece bp = new BoardPiece(actiPlayer);
        boardPieceState[row][col] = bp;
        return true;
    }

    private BoardState gameLogic(Player actiPlayer) {
        if (gameRowMatchingLogic(actiPlayer)
                || gameColMatchingLogic(actiPlayer)
                || gameDiagonalMatchingLogic(actiPlayer)) {
            return BoardState.WIN;
        }

        if (gameDrawLogic()) {
            return BoardState.DRAW;
        }

        return BoardState.ACTIVE;
    }

    private boolean gameDrawLogic() {
        for (int row = 0; row < boardSize; row++) {
            for (int col = 0; col < boardSize; col++) {
                if (boardPieceState[row][col] == null) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean gameRowMatchingLogic(Player actiPlayer) {
        for (int row = 0; row < boardSize; row++) {
            boolean matched = true;
            for (int col = 0; col < boardSize; col++) {
                BoardPiece piece = boardPieceState[row][col];
                if (piece == null || !piece.player.equals(actiPlayer)) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return true;
            }
        }
        return false;
    }

    private boolean gameColMatchingLogic(Player actiPlayer) {
        for (int col = 0; col < boardSize; col++) {
            boolean matched = true;
            for (int row = 0; row < boardSize; row++) {
                BoardPiece piece = boardPieceState[row][col];
                if (piece == null || !piece.player.equals(actiPlayer)) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return true;
            }
        }
        return false;
    }

    private boolean gameDiagonalMatchingLogic(Player actiPlayer) {
        boolean mainDiagMatched = true;
        boolean antiDiagMatched = true;

        for (int i = 0; i < boardSize; i++) {
            BoardPiece mainPiece = boardPieceState[i][i];
            if (mainPiece == null || !mainPiece.player.equals(actiPlayer)) {
                mainDiagMatched = false;
            }

            BoardPiece antiPiece = boardPieceState[i][boardSize - i - 1];
            if (antiPiece == null || !antiPiece.player.equals(actiPlayer)) {
                antiDiagMatched = false;
            }
        }

        return mainDiagMatched || antiDiagMatched;
    }

    private int[] takeInput(Player activePlayer) {
        while (true) {
            System.out.print(activePlayer.playerName + " enter your position (ex: 1, 2) for "
                    + activePlayer.playerSign.playerSignType + " : ");
            String position = scanner.nextLine();
            String[] filterInput = position.strip().split("\\s*,\\s*");

            // 1. Validate format (must have exactly 2 parts)
            if (filterInput.length != 2) {
                System.out.println("Invalid format! Please enter as 'row, col' (e.g., 1, 2).");
                continue;
            }

            try {
                // 2. Safely parse 1-based input into 0-based indices
                int row = Integer.parseInt(filterInput[0]);
                int col = Integer.parseInt(filterInput[1]);

                row -= 1;
                col -= 1;

                // 3. Check bounds first, then check if cell is empty
                if (isValidBounds(row, col) && isBoardPiecePositionEmpty(row, col)) {
                    return new int[] { row, col }; // No need for 'break' or closing scanner
                } else {
                    System.out.println("Invalid position! Out of bounds or already occupied.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid numbers! Please enter valid integers.");
            }
        }
    }

    private boolean isValidBounds(int row, int col) {
        return row >= 0 && row < boardSize && col >= 0 && col < boardSize;
    }

    private boolean isBoardPiecePositionEmpty(int row, int col) {
        // Check bounds first; if false, Java skips boardPiece[row][col] and avoids
        // crashing
        return row >= 0 && row < boardSize
                && col >= 0 && col < boardSize
                && boardPieceState[row][col] == null;
    }

    private void dispBoard() {

        int cellWidth = 5;

        // Print column numbers
        System.out.print("     ");
        for (int j = 1; j <= boardSize; j++) {
            System.out.printf("%-" + cellWidth + "d", j);
            System.out.print(" ");
        }
        System.out.println();

        // Print top border
        printBorder(cellWidth);

        for (int i = 0; i < boardSize; i++) {

            // Print row number
            System.out.printf("%-4d", i + 1);

            // Print cells
            for (int j = 0; j < boardSize; j++) {
                System.out.printf("| %-" + (cellWidth - 2) + "s ",
                        (boardPieceState[i][j] != null ? boardPieceState[i][j].player.getPlayerSign().getSignType()
                                : " "));
            }

            System.out.println("|");

            // Print horizontal border
            printBorder(cellWidth);
        }
    }

    private void printBorder(int cellWidth) {
        System.out.print("    +");
        for (int j = 0; j < boardSize; j++) {
            System.out.print("-".repeat(cellWidth));
            System.out.print("+");
        }
        System.out.println();
    }
}

public class TicTacToeLLDDemo {
    public void start() {
        PlayerSign playerSignx = new PlayerSignZ();
        PlayerSign playerSigno = new PlayerSignY();

        Player player1 = new Player1("Player 1", playerSignx);
        Player player2 = new Player1("Player 2", playerSigno);
        Player[] playingPlayers = { player1, player2 };

        Board tictactoeBoard = new Board(4, playingPlayers);
        tictactoeBoard.start();
    }

}
