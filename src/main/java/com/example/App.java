package com.example;

import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Main application class. Controls scene switching.
 */
public class App extends Application {

    private Stage stage;
    private final HighScoreManager highScoreManager = new HighScoreManager();

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        stage.setTitle("Smash the Clowns");
        showStartScene();
        stage.show()    ;
    }

    public void showStartScene() {
        StartScene start = new StartScene(this);
        stage.setScene(start.getScene());
    }

    public void startGame() {
        GameScene game = new GameScene(this, 30); // 30 seconds
        stage.setScene(game.getScene());
    }

    public void showGameOver(int finalScore) {
        highScoreManager.submitScore(finalScore); // Save high score if higher
        GameOverScene over = new GameOverScene(this, finalScore, highScoreManager.getHighScore());
        stage.setScene(over.getScene());
    }


        public static void main(String[] args) {
            launch(args);
    }

}
