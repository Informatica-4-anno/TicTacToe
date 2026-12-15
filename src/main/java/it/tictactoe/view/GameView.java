package it.tictactoe.view;

import java.util.function.BiConsumer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class GameView extends VBox {

    public enum Highlight { NONE, SELECTED, WINNING }

    private static final double CELL_SIZE = 100;
    private static final String CELL_STYLE = "-fx-font-size: 48px; -fx-font-weight: bold;";
    private static final String SELECTED_STYLE = CELL_STYLE + "-fx-text-fill: #d32f2f;";
    private static final String WINNING_STYLE = CELL_STYLE
            + "-fx-background-color: #a5d6a7; -fx-text-fill: #1b5e20; -fx-opacity: 1;";
    private static final String STATUS_STYLE = "-fx-font-size: 22px;";

    private final int size;
    private final Button[][] cells;
    private final Label statusLabel = new Label();
    private final Button resetButton = new Button("Nuova partita");

    // Disegna il piano di gioco (dimensione sizeXsize)
    public GameView(int size) {
        super(15);
        this.size = size;
        this.cells = new Button[size][size];

        setAlignment(Pos.CENTER);
        setPadding(new Insets(20));

        // Usa un Grid Pane contenente un Button per ogni cella
        GridPane grid = new GridPane();
        grid.setHgap(6);
        grid.setVgap(6);
        grid.setAlignment(Pos.CENTER);

        // Crea i Button e li inserisce nel Grid Pane
        forEachCell((r, c) -> {
            Button b = new Button();
            b.setPrefSize(CELL_SIZE, CELL_SIZE);
            b.setStyle(CELL_STYLE);
            cells[r][c] = b;
            grid.add(b, c, r);
        });
        // Aggiunge la label per il messaggio di stato
        statusLabel.setStyle(STATUS_STYLE);
        getChildren().addAll(statusLabel, grid, resetButton);
    }

    /** Il controller registra qui la reazione al clic su una cella (riga, colonna). */
    public void setOnCellClicked(BiConsumer<Integer, Integer> handler) {
        forEachCell((r, c) -> cells[r][c].setOnAction(e -> handler.accept(r, c)));
    }

    /** Registra l'evento per il bottone reset */
    public void setOnReset(Runnable handler) {
        resetButton.setOnAction(e -> handler.run());
    }

    // Cambia stato, colore e contenuto della cella in posizione r e c
    public void setCell(int r, int c, String text, boolean disabled, Highlight highlight) {
        cells[r][c].setText(text);
        cells[r][c].setDisable(disabled);
        cells[r][c].setStyle(switch (highlight) {
            case NONE     -> CELL_STYLE;
            case SELECTED -> SELECTED_STYLE;
            case WINNING  -> WINNING_STYLE;
        });
    }

    // Scrive il messaggio di stato
    public void setStatusText(String text) {
        statusLabel.setText(text);
    }

    // Dialog Box in caso di vincita
    public void showMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.initOwner(getScene().getWindow());
        alert.setTitle("Fine partita");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /** Interfaccia funzionale e funzione di utilità per 
     *  utilizzare la lambda.
     */
    
    // Funzione di utilità che ripete l'azione "CellAction" su tutte le celle
    private void forEachCell(CellAction action) {
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                action.apply(r, c);
            }
        }
    }

    @FunctionalInterface
    private interface CellAction {
        void apply(int r, int c);
    }
}
