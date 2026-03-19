package com.example;

import javafx.animation.*;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.util.Duration;

import java.util.Random;

/**
 * Gameplay scene.
 */
public class GameScene {

    private final App app;
    private final int gameSeconds;
    private int score = 0;
    private int timeLeft;

    private final Label scoreLabel = new Label();
    private final Label timeLabel = new Label();

    private Timeline popTimeline;
    private Timeline gameTimer;

    private static final int ROWS = 3;
    private static final int COLS = 5;

    private final Random rand = new Random();

    private ImageView[][] clowns = new ImageView[ROWS][COLS];

    private static final double SCENE_W = 900;
    private static final double SCENE_H = 600;

    public GameScene(App app, int seconds) {
        this.app = app;
        this.gameSeconds = seconds;
        this.timeLeft = seconds;
    }

    /** Helper: randomly returns one of the 3 clown images */
    private Image getRandomClownImage() {
        String[] files = {
                "/images/Julius1.jpg",
                "/images/Julius2.jpg",
                "/images/Julius3.jpg"
        };

        int index = rand.nextInt(files.length);
        return new Image(getClass().getResourceAsStream(files[index]));
    }

    /** Build the gameplay scene */
    public Scene getScene() {

        BorderPane root = new BorderPane();
        root.setPrefSize(SCENE_W, SCENE_H);

        // HUD
        scoreLabel.setText("Score: 0");
        scoreLabel.setFont(Font.font(22));
        scoreLabel.setTextFill(Color.WHITE);

        timeLabel.setText("Time: " + timeLeft);
        timeLabel.setFont(Font.font(22));
        timeLabel.setTextFill(Color.WHITE);

        HBox hud = new HBox(30, scoreLabel, timeLabel);
        hud.setAlignment(Pos.CENTER);
        hud.setStyle("-fx-background-color: #333; -fx-padding: 10;");
        root.setTop(hud);

        // Play area
        StackPane playArea = new StackPane();
        playArea.setPrefSize(SCENE_W, SCENE_H - 80);

        Group backdrop = Backdrop.buildBackdrop(SCENE_W, SCENE_H - 80, ROWS);
        playArea.getChildren().add(backdrop);

        // Grid of clowns
        GridPane clownGrid = new GridPane();
        clownGrid.setHgap(40);
        clownGrid.setVgap(20);
        clownGrid.setAlignment(Pos.CENTER);

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {

                StackPane cell = new StackPane();
                cell.setPrefSize(120, 120);

                ImageView clown = new ImageView(getRandomClownImage());
                clown.setFitWidth(90);
                clown.setPreserveRatio(true);
                clown.setVisible(false);

                clowns[r][c] = clown;

                cell.getChildren().add(clown);
                clownGrid.add(cell, c, r);

                GridPane.setHalignment(cell, HPos.CENTER);
                GridPane.setValignment(cell, VPos.CENTER);

                clown.setOnMouseClicked(e -> handleHit(clown));
            }
        }

        playArea.getChildren().add(clownGrid);
        root.setCenter(playArea);

        Scene scene = new Scene(root);

        startPopups();
        startGameTimer();

        scene.windowProperty().addListener((obs, oldW, newW) -> {
            if (newW == null) stopAllTimelines();
        });

        return scene;
    }

    /** Popup logic */
    private void startPopups() {
        popTimeline = new Timeline(new KeyFrame(Duration.millis(700), e -> {
            int r = rand.nextInt(ROWS);
            int c = rand.nextInt(COLS);

            ImageView chosen = clowns[r][c];

            // Give it a NEW random image every popup
            chosen.setImage(getRandomClownImage());

            if (chosen.isVisible() && chosen.getOpacity() == 1) return;

            showClown(chosen);
        }));

        popTimeline.setCycleCount(Animation.INDEFINITE);
        popTimeline.play();
    }

    /** Shows a clown for a short time */
    private void showClown(ImageView clown) {
        clown.setVisible(true);
        clown.setOpacity(1);
        clown.setScaleX(1);
        clown.setScaleY(1);
        clown.setTranslateX(0);
        clown.setTranslateY(0);
        clown.setRotate(0);

        PauseTransition hide = new PauseTransition(Duration.seconds(1.2));
        hide.setOnFinished(evt -> {
            if (clown.isVisible() && clown.getOpacity() == 1) clown.setVisible(false);
        });
        hide.play();
    }

    /** Hit animation */
    private void handleHit(ImageView clown) {
        if (!clown.isVisible() || clown.getOpacity() < 1) return;

        score++;
        scoreLabel.setText("Score: " + score);

        double angle = rand.nextDouble() * 360;
        double distance = 700 + rand.nextInt(300);

        TranslateTransition move = new TranslateTransition(Duration.seconds(0.8), clown);
        move.setByX(Math.cos(Math.toRadians(angle)) * distance);
        move.setByY(Math.sin(Math.toRadians(angle)) * distance);

        RotateTransition spin = new RotateTransition(Duration.seconds(0.8), clown);
        spin.setByAngle(720 + rand.nextInt(360));

        ScaleTransition shrink = new ScaleTransition(Duration.seconds(0.8), clown);
        shrink.setToX(0.1);
        shrink.setToY(0.1);

        FadeTransition fade = new FadeTransition(Duration.seconds(0.8), clown);
        fade.setToValue(0);

        ParallelTransition hitAnim = new ParallelTransition(move, spin, shrink, fade);

        hitAnim.setOnFinished(ev -> resetClown(clown));
        hitAnim.play();
    }

    /** Reset clown to normal state */
    private void resetClown(ImageView clown) {
        clown.setVisible(false);
        clown.setOpacity(1);
        clown.setScaleX(1);
        clown.setScaleY(1);
        clown.setTranslateX(0);
        clown.setTranslateY(0);
        clown.setRotate(0);
    }

    /** Game countdown timer */
    private void startGameTimer() {
        timeLabel.setText("Time: " + timeLeft);

        gameTimer = new Timeline(new KeyFrame(Duration.seconds(1), evt -> {
            timeLeft--;
            timeLabel.setText("Time: " + timeLeft);

            if (timeLeft <= 0) {
                stopAllTimelines();
                PauseTransition p = new PauseTransition(Duration.millis(200));
                p.setOnFinished(e -> app.showGameOver(score));
                p.play();
            }
        }));

        gameTimer.setCycleCount(gameSeconds);
        gameTimer.play();
    }

    /** Cleanup */
    private void stopAllTimelines() {
        if (popTimeline != null) {
            popTimeline.stop();
            popTimeline = null;
        }
        if (gameTimer != null) {
            gameTimer.stop();
            gameTimer = null;
        }
    }
}
