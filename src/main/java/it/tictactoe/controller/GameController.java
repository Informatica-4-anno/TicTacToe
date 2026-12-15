package it.tictactoe.controller;

import it.tictactoe.model.Board;
import it.tictactoe.model.Player;
import it.tictactoe.view.GameView;
import it.tictactoe.view.GameView.Highlight;
import it.tictactoe.model.GameStatus;

public class GameController {

    private final Board board;
    private final GameView view;

    public GameController(Board board, GameView view) {
        this.board = board;
        this.view = view;
        
        // Setta gli Event handler
        view.setOnCellClicked(this::handleCellClick);
        view.setOnReset(this::handleReset);

        // Metodo che allinea la view alla board (nel modello)
        updateView();
    }

    private void handleCellClick(int r, int c) {
        if (board.play(r, c)) {
            updateView();
            if (board.getStatus() == GameStatus.WON) {
                view.showMessage("Ha vinto il giocatore " + board.getWinner());
            }
        }
    }
    
    private void handleReset() {
        board.reset();
        updateView();
    }

    private void updateView() {
        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
            	// Legge la cella dalla board
                Player p = board.getCell(r, c);
                // La sincronizza nella view
                view.setCell(r, c, p == null ? "" : p.name(),
                        !board.isClickable(r, c),
                        highlightOf(r, c));
            }
        }
        // Aggiorna il messaggio di stato
        view.setStatusText(statusMessage());
    }
    
    // Evidenzia le celle se selezionate o in caso di vittoria
    private Highlight highlightOf(int r, int c) {
        if (board.isWinningCell(r, c))   return Highlight.WINNING;
        if (board.isSelectedPiece(r, c)) return Highlight.SELECTED;
        return Highlight.NONE;
    }

    // Aggiorna il messaggio di stato
    private String statusMessage() {
        return switch (board.getStatus()) {
            case WON            -> "Ha vinto " + board.getWinner() + "!";
            case PHASE1, PHASE2 -> "Turno di: " + board.getCurrent();
        };
    }
}
