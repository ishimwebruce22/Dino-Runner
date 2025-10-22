package com.example.dinnorunner.models;

public class Level {
    private String name;
    private int backgroundResourceId;
    private int backgroundColor;
    private int textColor;
    private int[] obstacleResourceIds;
    private float baseSpeed;
    private float difficultyMultiplier;
    private int unlockRequirement;
    private boolean isUnlocked;

    public Level(String name, int backgroundResourceId, int backgroundColor,
                 int textColor, int[] obstacleResourceIds, float baseSpeed,
                 float difficultyMultiplier, int unlockRequirement) {
        this.name = name;
        this.backgroundResourceId = backgroundResourceId;
        this.backgroundColor = backgroundColor;
        this.textColor = textColor;
        this.obstacleResourceIds = obstacleResourceIds;
        this.baseSpeed = baseSpeed;
        this.difficultyMultiplier = difficultyMultiplier;
        this.unlockRequirement = unlockRequirement;
        this.isUnlocked = (unlockRequirement == 0); // First level unlocked by default
    }

    public Level(String levelName, int levelBg, int[] levelObstacles, int levelTextColor) {
    }

    // Getters
    public String getName() { return name; }
    public int getBackgroundResourceId() { return backgroundResourceId; }
    public int getBackgroundColor() { return backgroundColor; }
    public int getTextColor() { return textColor; }
    public int[] getObstacleResourceIds() { return obstacleResourceIds; }
    public float getBaseSpeed() { return baseSpeed; }
    public float getDifficultyMultiplier() { return difficultyMultiplier; }
    public int getUnlockRequirement() { return unlockRequirement; }
    public boolean isUnlocked() { return isUnlocked; }

    // Setters
    public void setUnlocked(boolean unlocked) { this.isUnlocked = unlocked; }
}