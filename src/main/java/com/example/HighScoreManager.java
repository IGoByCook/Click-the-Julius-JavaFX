package com.example;

import java.io.*;

/**
 * Simple high score manager using a text file.
 */
public class HighScoreManager {

    private static final String FILE_NAME = "highscore.txt";
    private int highScore = 0;

    public HighScoreManager() {
        loadHighScore();
    }

    public int getHighScore() { return highScore; }

    public void submitScore(int score) {
        if (score > highScore) {
            highScore = score;
            saveHighScore();
        }
    }

    private void loadHighScore() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            highScore = Integer.parseInt(reader.readLine().trim());
        } catch (Exception e) {
            highScore = 0;
        }
    }

    private void saveHighScore() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            writer.println(highScore);
        } catch (IOException e) {
            System.out.println("Could not save high score.");
        }
    }
}
