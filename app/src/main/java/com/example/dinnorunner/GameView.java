package com.example.dinnorunner;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.MotionEvent;
import com.example.dinnorunner.models.*;
import com.example.dinnorunner.models.Character;
import com.example.dinnorunner.utils.*;

public class GameView extends SurfaceView implements SurfaceHolder.Callback {
    private GameEngine gameEngine;
    private SurfaceHolder surfaceHolder;
    private boolean isGameRunning = false;
    private boolean isPaused = false; // NEW: Track pause state
    private Paint paint;

    // Game objects
    private Character character;
    private Level currentLevel;
    private GameState gameState;

    // Bitmaps for sprites
    private Bitmap characterBitmap;
    private Bitmap backgroundBitmap;
    private Bitmap[] obstacleBitmaps;

    // IMPROVEMENT: Track background scroll position for smooth pause/resume
    private float backgroundScrollX = 0f;

    public GameView(Context context, Level level, Character selectedCharacter) {
        super(context);
        surfaceHolder = getHolder();
        surfaceHolder.addCallback(this);

        this.currentLevel = level;
        this.character = selectedCharacter;

        // Initialize paint
        paint = new Paint();
        paint.setAntiAlias(true);

        // Initialize game state
        gameState = new GameState();

        // Load sprites
        loadSprites(context);

        // Initialize game engine
        gameEngine = new GameEngine(this, gameState);

        setFocusable(true);
    }

    private void loadSprites(Context context) {
        // Load character sprite based on selection
        int characterResourceId = character.getResourceId();
        characterBitmap = BitmapFactory.decodeResource(getResources(), characterResourceId);

        // Load background based on level
        int backgroundResourceId = currentLevel.getBackgroundResourceId();
        backgroundBitmap = BitmapFactory.decodeResource(getResources(), backgroundResourceId);

        // Scale background to screen size
        backgroundBitmap = Bitmap.createScaledBitmap(backgroundBitmap,
                getResources().getDisplayMetrics().widthPixels,
                getResources().getDisplayMetrics().heightPixels, false);

        // Load obstacle sprites
        loadObstacleSprites(context);
    }

    private void loadObstacleSprites(Context context) {
        int[] obstacleIds = currentLevel.getObstacleResourceIds();
        obstacleBitmaps = new Bitmap[obstacleIds.length];

        for (int i = 0; i < obstacleIds.length; i++) {
            obstacleBitmaps[i] = BitmapFactory.decodeResource(getResources(), obstacleIds[i]);
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            if (gameState.isGameOver()) {
                // Restart game
                restartGame();
            } else if (!isPaused) { // IMPROVEMENT: Only allow jump when not paused
                // Jump
                character.jump();
            }
            return true;
        }
        return super.onTouchEvent(event);
    }

    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (canvas == null) return;

        // Clear canvas
        canvas.drawColor(currentLevel.getBackgroundColor());

        // Draw scrolling background
        drawScrollingBackground(canvas);

        // Draw character
        drawCharacter(canvas);

        // Draw obstacles
        drawObstacles(canvas);

        // Draw UI elements
        drawUI(canvas);

        // NEW: Draw pause overlay if game is paused
        if (isPaused && !gameState.isGameOver()) {
            drawPauseScreen(canvas);
        }

        // Draw game over screen if needed
        if (gameState.isGameOver()) {
            drawGameOverScreen(canvas);
        }
    }

    private void drawScrollingBackground(Canvas canvas) {
        // IMPROVEMENT: Only scroll background when game is running (not paused or game over)
        if (!isPaused && !gameState.isGameOver()) {
            backgroundScrollX -= gameState.getScrollSpeed() * 0.5f;
        }

        // Calculate background position with proper wrapping
        int bgX = (int) backgroundScrollX % backgroundBitmap.getWidth();
        if (bgX > 0) bgX -= backgroundBitmap.getWidth(); // Ensure proper negative scrolling

        // Draw two background images for seamless scrolling
        canvas.drawBitmap(backgroundBitmap, bgX, 0, paint);
        canvas.drawBitmap(backgroundBitmap, bgX + backgroundBitmap.getWidth(), 0, paint);
    }

    private void drawCharacter(Canvas canvas) {
        canvas.drawBitmap(characterBitmap, character.getX(), character.getY(), paint);
    }

    private void drawObstacles(Canvas canvas) {
        for (Obstacle obstacle : gameState.getObstacles()) {
            int obstacleType = obstacle.getType();
            if (obstacleType < obstacleBitmaps.length) {
                canvas.drawBitmap(obstacleBitmaps[obstacleType],
                        obstacle.getX(), obstacle.getY(), paint);
            }
        }
    }

    private void drawUI(Canvas canvas) {
        // Draw score
        paint.setColor(currentLevel.getTextColor());
        paint.setTextSize(60);
        canvas.drawText("Score: " + gameState.getScore(), 50, 100, paint);

        // Draw level info
        paint.setTextSize(40);
        canvas.drawText("Level: " + currentLevel.getName(), 50, 160, paint);
    }

    // NEW: Draw pause screen overlay
    private void drawPauseScreen(Canvas canvas) {
        // Semi-transparent dark overlay
        paint.setColor(0x80000000); // 50% transparent black
        canvas.drawRect(0, 0, getWidth(), getHeight(), paint);

        // Pause title text
        paint.setColor(0xFFFFFFFF); // White
        paint.setTextSize(100);
        paint.setTextAlign(Paint.Align.CENTER);
        canvas.drawText("PAUSED", getWidth() / 2f, getHeight() / 2f - 80, paint);

        // Instruction text
        paint.setTextSize(50);
        canvas.drawText("Press Resume to continue", getWidth() / 2f, getHeight() / 2f + 40, paint);

        // Current score during pause
        paint.setTextSize(40);
        canvas.drawText("Current Score: " + gameState.getScore(),
                getWidth() / 2f, getHeight() / 2f + 120, paint);

        // Reset text alignment for other drawing operations
        paint.setTextAlign(Paint.Align.LEFT);
    }

    private void drawGameOverScreen(Canvas canvas) {
        // Semi-transparent overlay
        paint.setColor(0x80000000);
        canvas.drawRect(0, 0, getWidth(), getHeight(), paint);

        // Game over text
        paint.setColor(0xFFFFFFFF);
        paint.setTextSize(80);
        paint.setTextAlign(Paint.Align.CENTER);
        canvas.drawText("GAME OVER", getWidth() / 2, getHeight() / 2 - 100, paint);

        paint.setTextSize(60);
        canvas.drawText("Score: " + gameState.getScore(), getWidth() / 2, getHeight() / 2, paint);
        canvas.drawText("Tap to restart", getWidth() / 2, getHeight() / 2 + 100, paint);

        paint.setTextAlign(Paint.Align.LEFT);
    }

    public void update() {
        // IMPROVEMENT: Check isPaused in addition to other conditions
        if (!isGameRunning || gameState.isGameOver() || isPaused) return;

        // Update character physics
        character.update();

        // Update obstacles
        updateObstacles();

        // Check collisions
        checkCollisions();

        // Update score
        gameState.updateScore();

        // Increase difficulty over time
        gameState.updateDifficulty(currentLevel);
    }

    private void updateObstacles() {
        // Remove off-screen obstacles
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            gameState.getObstacles().removeIf(obstacle -> obstacle.getX() < -obstacle.getWidth());
        } else {
            // IMPROVEMENT: Alternative for older Android versions
            java.util.Iterator<Obstacle> iterator = gameState.getObstacles().iterator();
            while (iterator.hasNext()) {
                Obstacle obstacle = iterator.next();
                if (obstacle.getX() < -obstacle.getWidth()) {
                    iterator.remove();
                }
            }
        }

        // Spawn new obstacles
        if (gameState.shouldSpawnObstacle()) {
            spawnObstacle();
        }

        // Update obstacle positions
        for (Obstacle obstacle : gameState.getObstacles()) {
            obstacle.update(gameState.getScrollSpeed());
        }
    }

    private void spawnObstacle() {
        int obstacleType = (int) (Math.random() * obstacleBitmaps.length);
        int x = getWidth() + 100;
        int y = getHeight() - 150 - obstacleBitmaps[obstacleType].getHeight();

        Obstacle obstacle = new Obstacle(x, y, obstacleType,
                obstacleBitmaps[obstacleType].getWidth(),
                obstacleBitmaps[obstacleType].getHeight());

        gameState.addObstacle(obstacle);
    }

    private void checkCollisions() {
        for (Obstacle obstacle : gameState.getObstacles()) {
            if (character.collidesWith(obstacle)) {
                gameState.setGameOver(true);
                gameEngine.onGameOver();
                break;
            }
        }
    }



    private void restartGame() {
        gameState.reset();
        character.reset();
        isPaused = false; // IMPROVEMENT: Reset pause state on restart
        backgroundScrollX = 0f; // IMPROVEMENT: Reset background position
        isGameRunning = true;
    }

    // NEW: Pause the game
    /**
     * Pauses the game. All game updates stop, but the current state is preserved.
     * The game can be resumed later from exactly where it was paused.
     */
    public void pauseGame() {
        if (!gameState.isGameOver()) { // Only pause if game is not over
            isPaused = true;
        }
    }

    // NEW: Resume the game
    /**
     * Resumes the game from a paused state. All game updates continue normally.
     */
    public void resumeGame() {
        if (isPaused) { // Check if the game is actually paused
            isPaused = false;
            // Optionally, ensure the game loop is active if it was stopped.
            // This is good practice for lifecycle management.
            if (!gameEngine.isRunning()) {
                gameEngine.startGameLoop();
            }
        }
    }

    // NEW: Check if game is paused
    /**
     * @return true if the game is currently paused, false otherwise
     */
    public boolean isPaused() {
        return isPaused;
    }

    // NEW: Toggle pause state
    /**
     * Toggles between paused and unpaused states.
     * Useful for a single pause/resume button.
     */
    public void togglePause() {
        if (isPaused) {
            resumeGame();
        } else {
            pauseGame();
        }
    }

    @Override
    public void surfaceCreated(SurfaceHolder holder) {
        isGameRunning = true;
        gameEngine.startGameLoop();
    }

    @Override
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
        // Handle surface changes if needed
    }

    @Override
    public void surfaceDestroyed(SurfaceHolder holder) {
        boolean retry = true;
        isGameRunning = false;

        while (retry) {
            try {
                gameEngine.stopGameLoop();
                retry = false;
            } catch (InterruptedException e) {
                // Will try again
            }
        }
    }

    // Getters
    public boolean isGameRunning() { return isGameRunning; }
    public GameState getGameState() { return gameState; }
    public Character getCharacter() { return character; }
    public Level getCurrentLevel() { return currentLevel; }
}