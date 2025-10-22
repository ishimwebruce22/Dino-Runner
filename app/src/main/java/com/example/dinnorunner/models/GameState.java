package com.example.dinnorunner.models;


import java.util.ArrayList;
import java.util.List;
import com.example.dinnorunner.utils.Constants;

public class GameState {
    private int score;
    private boolean isGameOver;
    private float scrollSpeed;
    private long lastObstacleSpawn;
    private int obstacleSpawnDelay;
    private List<Obstacle> obstacles;

    public GameState() {
        reset();
    }

    public void reset() {
        score = 0;
        isGameOver = false;
        scrollSpeed = Constants.BASE_SCROLL_SPEED;
        lastObstacleSpawn = System.currentTimeMillis();
        obstacleSpawnDelay = Constants.BASE_OBSTACLE_SPAWN_DELAY;
        obstacles = new ArrayList<>();
    }

    public void updateScore() {
        if (!isGameOver) {
            score += 1; // Increase score over time
        }
    }

    public void updateDifficulty(Level level) {
        // Gradually increase speed and spawn rate
        float timeMultiplier = 1 + (score / 1000.0f);
        scrollSpeed = level.getBaseSpeed() * timeMultiplier * level.getDifficultyMultiplier();

        // Decrease spawn delay (increase spawn rate)
        obstacleSpawnDelay = Math.max(Constants.MIN_OBSTACLE_SPAWN_DELAY,
                (int) (Constants.BASE_OBSTACLE_SPAWN_DELAY / timeMultiplier));
    }

    public boolean shouldSpawnObstacle() {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastObstacleSpawn > obstacleSpawnDelay) {
            lastObstacleSpawn = currentTime;
            return true;
        }
        return false;
    }

    public void addObstacle(Obstacle obstacle) {
        obstacles.add(obstacle);
    }

    // Getters and setters
    public int getScore() { return score; }
    public boolean isGameOver() { return isGameOver; }
    public float getScrollSpeed() { return scrollSpeed; }
    public List<Obstacle> getObstacles() { return obstacles; }

    public void setScore(int score) { this.score = score; }
    public void setGameOver(boolean gameOver) { this.isGameOver = gameOver; }
}

