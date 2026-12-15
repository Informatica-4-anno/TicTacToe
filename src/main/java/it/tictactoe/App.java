package it.tictactoe;

import it.tictactoe.controller.GameController;
import it.tictactoe.model.Board;
import it.tictactoe.view.GameView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
    	// Pattern MVC
        Board model = new Board();     				// Model
        GameView view = new GameView(Board.SIZE);   // View
        new GameController(model, view);			// Controller

        stage.setTitle("BoB Tic Tac Toe");
        stage.setScene(new Scene(view, 380, 480));
        stage.setResizable(false);
        stage.show(); 
    }

    public static void main(String[] args) {
        launch(args);
    }
}
