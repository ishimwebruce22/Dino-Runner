package com.example.dinnorunner;


import android.graphics.Canvas;
import com.example.dinnorunner.models.GameState;
import com.example.dinnorunner.utils.Constants;

public class GameEngine extends Thread {
    private GameView gameView;
    private GameState gameState;
    boolean isRunning = false;
    private long lastTime;

    public GameEngine(GameView gameView, GameState gameState) {
        this.gameView = gameView;
        this.gameState = gameState;
        lastTime = System.currentTimeMillis();
    }

    public void startGameLoop() {
        isRunning = true;
        start();
    }

    public void stopGameLoop() throws InterruptedException {
        isRunning = false;
        join();
    }

    @Override
    public void run() {
        while (isRunning) {
            long currentTime = System.currentTimeMillis();
            long deltaTime = currentTime - lastTime;

            if (deltaTime >= Constants.FRAME_RATE_MS) {
                // Update game logic
                gameView.update();

                // Draw frame
                Canvas canvas = gameView.getHolder().lockCanvas();
                if (canvas != null) {
                    gameView.draw(canvas);
                    gameView.getHolder().unlockCanvasAndPost(canvas);
                }

                lastTime = currentTime;
            }

            // Small sleep to prevent excessive CPU usage
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                break;
            }
        }
    }
    public boolean isRunning(){
        return isRunning;
    }

    public void onGameOver() {
        // Handle game over logic
        gameState.setGameOver(true);

        // Save high score if needed
        // This will be handled by the activity
    }
}