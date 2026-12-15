package it.tictactoe.model;

import java.util.Arrays;

public class Board {
    public static final int SIZE = 3;
    private static final int PIECES_PER_PLAYER = 3;

    private final Player[][] cells = new Player[SIZE][SIZE];
    private Player current;
    private Player winner;
    private GameStatus status;
    private MoveStatus moveStatus;
    private int placedPieces;
    private int selectedRow, selectedCol;
    private int[] winningLine; // {riga, colonna, dRiga, dColonna}; null se non c'è tris

    public Board() {
        reset();
    }

    public void reset() {
        for (Player[] row : cells) {
            Arrays.fill(row, null);
        }
        current = Player.X;
        winner = null;
        status = GameStatus.PHASE1;
        moveStatus = MoveStatus.SELECT_PIECE;
        placedPieces = 0;
        winningLine = null;
    }

    /** Indica se la cella può essere cliccata nello stato attuale del gioco. */
    public boolean isClickable(int r, int c) {
        return switch (status) {
            case PHASE1 -> cells[r][c] == null;
            case PHASE2 -> moveStatus == MoveStatus.SELECT_PIECE
                    ? cells[r][c] == current
                    : isSelected(r, c) || (cells[r][c] == null && isAdjacentToSelected(r, c));
            case WON -> false;
        };
    }

    /** Esegue la mossa del giocatore corrente. Restituisce false se non valida. */
    public boolean play(int r, int c) {
        if (!isClickable(r, c)) {
            return false;
        }
        if (status == GameStatus.PHASE1) {
            placePiece(r, c);
        } else {
            handlePhase2Click(r, c);
        }
        return true;
    }

    private void placePiece(int r, int c) {
        cells[r][c] = current;
        placedPieces++;
        endTurn();
        if (status == GameStatus.PHASE1 && placedPieces == 2 * PIECES_PER_PLAYER) {
            status = GameStatus.PHASE2;
        }
    }

    private void handlePhase2Click(int r, int c) {
        if (moveStatus == MoveStatus.SELECT_PIECE) {
            selectedRow = r;
            selectedCol = c;
            moveStatus = MoveStatus.SELECT_TARGET;
        } else if (isSelected(r, c)) {
            moveStatus = MoveStatus.SELECT_PIECE;
        } else {
            cells[selectedRow][selectedCol] = null;
            cells[r][c] = current;
            moveStatus = MoveStatus.SELECT_PIECE;
            endTurn();
        }
    }

    private void endTurn() {
        winningLine = findWinningLine(current);
        if (winningLine != null) {
            winner = current;
            status = GameStatus.WON;
        } else {
            current = current.opposite();
        }
    }

    private boolean isSelected(int r, int c) {
        return r == selectedRow && c == selectedCol;
    }

    private boolean isAdjacentToSelected(int r, int c) {
        return Math.max(Math.abs(selectedRow - r), Math.abs(selectedCol - c)) == 1;
    }

    /** Restituisce {riga, colonna, dRiga, dColonna} della linea vincente, oppure null. */
    private int[] findWinningLine(Player p) {
        for (int i = 0; i < SIZE; i++) {
            if (isLineOwnedBy(p, i, 0, 0, 1)) return new int[] { i, 0, 0, 1 };
            if (isLineOwnedBy(p, 0, i, 1, 0)) return new int[] { 0, i, 1, 0 };
        }
        if (isLineOwnedBy(p, 0, 0, 1, 1))         return new int[] { 0, 0, 1, 1 };
        if (isLineOwnedBy(p, 0, SIZE - 1, 1, -1)) return new int[] { 0, SIZE - 1, 1, -1 };
        return null;
    }

    /** Controlla SIZE celle a partire da (r, c), avanzando di (dr, dc) a ogni passo. */
    private boolean isLineOwnedBy(Player p, int r, int c, int dr, int dc) {
        for (int k = 0; k < SIZE; k++) {
            if (cells[r + k * dr][c + k * dc] != p) {
                return false;
            }
        }
        return true;
    }

    /** True se la cella contiene la pedina scelta per lo spostamento (fase 2). */
    public boolean isSelectedPiece(int r, int c) {
        return status == GameStatus.PHASE2
                && moveStatus == MoveStatus.SELECT_TARGET
                && isSelected(r, c);
    }

    /** True se la cella fa parte del tris vincente. */
    public boolean isWinningCell(int r, int c) {
        if (winningLine == null) {
            return false;
        }
        for (int k = 0; k < SIZE; k++) {
            if (r == winningLine[0] + k * winningLine[2]
                    && c == winningLine[1] + k * winningLine[3]) {
                return true;
            }
        }
        return false;
    }

    /** Restituisce il giocatore nella cella, oppure null se vuota. */
    public Player getCell(int r, int c) { return cells[r][c]; }
    public Player getCurrent()          { return current; }
    public Player getWinner()           { return winner; }
    public GameStatus getStatus()       { return status; }
}
