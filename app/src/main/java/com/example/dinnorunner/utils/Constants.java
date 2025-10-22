package com.example.dinnorunner.utils;

public class Constants {
    // Game Loop
    public static final int FRAME_RATE_MS = 16; // ~60 FPS

    // Character Physics
    public static final float CHARACTER_START_X = 150f;
    public static final float GRAVITY = 1.5f;
    public static final float JUMP_VELOCITY = -25f;

    // Scrolling
    public static final float BASE_SCROLL_SPEED = 12f;

    // Obstacles
    public static final int BASE_OBSTACLE_SPAWN_DELAY = 2000; // milliseconds
    public static final int MIN_OBSTACLE_SPAWN_DELAY = 800;   // milliseconds

    // Unlock Requirements
    public static final int LEVEL_2_UNLOCK_SCORE = 2000;
    public static final int LEVEL_3_UNLOCK_SCORE = 2000;

    // Screen
    public static final int GROUND_HEIGHT = 150; // pixels from bottom
}
