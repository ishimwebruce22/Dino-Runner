package com.example.dinnorunner.models;


import com.example.dinnorunner.utils.Constants;

public class Character {
    private float x, y;
    private float velocityY;
    private boolean isJumping;
    private boolean isOnGround;

    private int width, height;
    private int resourceId;
    private String name;

    // Ground level
    private float groundLevel;

    public Character(String name, int resourceId, int width, int height) {
        this.name = name;
        this.resourceId = resourceId;
        this.width = width;
        this.height = height;
        this.groundLevel = groundLevel;

        reset();
    }

    public void reset() {
        x = Constants.CHARACTER_START_X;
        y = groundLevel - height;
        velocityY = 0;
        isJumping = false;
        isOnGround = true;
    }

    public void jump() {
        if (isOnGround && !isJumping) {
            velocityY = Constants.JUMP_VELOCITY;
            isJumping = true;
            isOnGround = false;
        }
    }

    public void update() {
        // Apply gravity
        if (!isOnGround) {
            velocityY += Constants.GRAVITY;
            y += velocityY;

            // Check if landed
            if (y >= groundLevel - height) {
                y = groundLevel - height;
                velocityY = 0;
                isJumping = false;
                isOnGround = true;
            }
        }
    }

    public boolean collidesWith(Obstacle obstacle) {
        return x < obstacle.getX() + obstacle.getWidth() &&
                x + width > obstacle.getX() &&
                y < obstacle.getY() + obstacle.getHeight() &&
                y + height > obstacle.getY();
    }

    // Getters and setters
    public float getX() { return x; }
    public float getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getResourceId() { return resourceId; }
    public String getName() { return name; }
    public boolean isOnGround() { return isOnGround; }
    public boolean isJumping() { return isJumping; }
}
