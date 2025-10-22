package com.example.dinnorunner.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class PreferencesManager {
    private static final String PREFERENCES_NAME = "DinoRunnerPrefs";
    private static final String KEY_HIGH_SCORE = "high_score";
    private static final String KEY_SOUND_ENABLED = "sound_enabled";
    private static final String KEY_MUSIC_ENABLED = "music_enabled";
    private static final String KEY_LEVEL_1_BEST = "level_1_best";
    private static final String KEY_LEVEL_2_BEST = "level_2_best";
    private static final String KEY_LEVEL_3_BEST = "level_3_best";
    private static final String KEY_LEVEL_2_UNLOCKED = "level_2_unlocked";
    private static final String KEY_LEVEL_3_UNLOCKED = "level_3_unlocked";

    private SharedPreferences preferences;

    public PreferencesManager(Context context) {
        preferences = context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE);
    }

    // High Score Management
    public int getHighScore() {
        return preferences.getInt(KEY_HIGH_SCORE, 0);
    }

    public void setHighScore(int score) {
        if (score > getHighScore()) {
            preferences.edit().putInt(KEY_HIGH_SCORE, score).apply();
        }
    }

    // Level Best Scores
    public int getLevelBestScore(int levelNumber) {
        String key = "level_" + levelNumber + "_best";
        return preferences.getInt(key, 0);
    }

    public void setLevelBestScore(int levelNumber, int score) {
        String key = "level_" + levelNumber + "_best";
        if (score > getLevelBestScore(levelNumber)) {
            preferences.edit().putInt(key, score).apply();
            setHighScore(score); // Also update overall high score
        }
    }

    // Level Unlocking
    public boolean isLevelUnlocked(int levelNumber) {
        if (levelNumber == 1) return true; // First level always unlocked

        String key = "level_" + levelNumber + "_unlocked";
        return preferences.getBoolean(key, false);
    }

    public void unlockLevel(int levelNumber) {
        String key = "level_" + levelNumber + "_unlocked";
        preferences.edit().putBoolean(key, true).apply();
    }

    public void checkAndUnlockLevels() {
        // Unlock level 2 if level 1 score >= 2000
        if (getLevelBestScore(1) >= 2000) {
            unlockLevel(2);
        }

        // Unlock level 3 if level 2 score >= 2000
        if (getLevelBestScore(2) >= 2000) {
            unlockLevel(3);
        }
    }

    // Sound Settings
    public boolean isSoundEnabled() {
        return preferences.getBoolean(KEY_SOUND_ENABLED, true);
    }

    public void setSoundEnabled(boolean enabled) {
        preferences.edit().putBoolean(KEY_SOUND_ENABLED, enabled).apply();
    }

    public boolean isMusicEnabled() {
        return preferences.getBoolean(KEY_MUSIC_ENABLED, true);
    }

    public void setMusicEnabled(boolean enabled) {
        preferences.edit().putBoolean(KEY_MUSIC_ENABLED, enabled).apply();
    }
}

