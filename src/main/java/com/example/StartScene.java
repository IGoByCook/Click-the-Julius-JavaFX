package com.example;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Start menu scene.
 */
public class StartScene {

    private final App app;

    public StartScene(App app) {
        this.app = app;
    }

    public Scene getScene() {
        Label title = new Label("Smash the Clowns!");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 48));
        title.setTextFill(Color.DARKRED);

        Label subtitle = new Label("Hit as many clowns as you can in 30 seconds");
        subtitle.setFont(Font.font(18));

        Button startBtn = new Button("Start Game");
        startBtn.setPrefWidth(200);
        startBtn.setPrefHeight(48);
        startBtn.setOnAction(e -> app.startGame());

        VBox root = new VBox(20, title, subtitle, startBtn);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #ffe6e6, #fff5f0);");
        root.setPrefSize(900, 600);

        return new Scene(root);
    }
}
