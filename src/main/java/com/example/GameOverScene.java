package com.example;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

/**
 * Game over scene showing score and high score.
 */
public class GameOverScene {

    private final Scene scene;

    public GameOverScene(App app, int score, int highScore) {
        Text title = new Text("Game Over");
        title.setFont(Font.font(40));

        Text finalScore = new Text("Your Score: " + score);
        finalScore.setFont(Font.font(24));

        Text highScoreText = new Text("High Score: " + highScore);
        highScoreText.setFont(Font.font(28));

        Button replay = new Button("Play Again");
        replay.setOnAction(e -> app.startGame());

        Button menu = new Button("Main Menu");
        menu.setOnAction(e -> app.showStartScene());

        VBox root = new VBox(20, title, finalScore, highScoreText, replay, menu);
        root.setAlignment(Pos.CENTER);
        root.setPrefSize(900, 600);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #fff9e6, #ffe6f0);");

        scene = new Scene(root);
    }

    public Scene getScene() {
        return scene;
    }
}
