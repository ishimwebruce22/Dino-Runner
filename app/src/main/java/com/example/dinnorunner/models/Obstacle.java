package com.example.dinnorunner.models;


public class Obstacle {
    private float x, y;
    private int width, height;
    private int type; // Index for different obstacle sprites

    public Obstacle(float x, float y, int type, int width, int height) {
        this.x = x;
        this.y = y;
        this.type = type;
        this.width = width;
        this.height = height;
    }

    public void update(float scrollSpeed) {
        x -= scrollSpeed;
    }

    // Getters
    public float getX() { return x; }
    public float getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getType() { return type; }

    // Setters
    public void setX(float x) { this.x = x; }
    public void setY(float y) { this.y = y; }
}
