package com.example.dinnorunner;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;
import com.example.dinnorunner.utils.PreferencesManager;
import com.example.dinnorunner.utils.SoundManager;

public class LevelSelectionActivity extends Activity {
    private PreferencesManager preferencesManager;
    private SoundManager soundManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_level_selection);

        preferencesManager = new PreferencesManager(this);
        soundManager = new SoundManager(this);

        initializeViews();
        updateLevelStates();
    }

    private void initializeViews() {
        // Level containers
        LinearLayout level1Container = findViewById(R.id.level_1_container);
        LinearLayout level2Container = findViewById(R.id.level_2_container);
        LinearLayout level3Container = findViewById(R.id.level_3_container);

        // Best score texts
        TextView level1BestScore = findViewById(R.id.level_1_best_score);
        TextView level2BestScore = findViewById(R.id.level_2_best_score);
        TextView level3BestScore = findViewById(R.id.level_3_best_score);

        Button backButton = findViewById(R.id.btn_back);

        // Set click listeners
        level1Container.setOnClickListener(v -> selectLevel(0));
        level2Container.setOnClickListener(v -> selectLevel(1));
        level3Container.setOnClickListener(v -> selectLevel(2));

        backButton.setOnClickListener(v -> {
            soundManager.playButtonSound();
            finish();
        });

        // Update best scores
        level1BestScore.setText("Best: " + preferencesManager.getLevelBestScore(1));
        level2BestScore.setText("Best: " + preferencesManager.getLevelBestScore(2));
        level3BestScore.setText("Best: " + preferencesManager.getLevelBestScore(3));
    }

    private void updateLevelStates() {
        preferencesManager.checkAndUnlockLevels();

        LinearLayout level2Container = findViewById(R.id.level_2_container);
        LinearLayout level3Container = findViewById(R.id.level_3_container);
        TextView level2UnlockText = findViewById(R.id.level_2_unlock_text);
        TextView level3UnlockText = findViewById(R.id.level_3_unlock_text);

        // Update level 2 state
        if (!preferencesManager.isLevelUnlocked(2)) {
            level2Container.setAlpha(0.5f);
            level2UnlockText.setVisibility(View.VISIBLE);
        } else {
            level2Container.setAlpha(1.0f);
            level2UnlockText.setVisibility(View.GONE);
        }

        // Update level 3 state
        if (!preferencesManager.isLevelUnlocked(3)) {
            level3Container.setAlpha(0.5f);
            level3UnlockText.setVisibility(View.VISIBLE);
        } else {
            level3Container.setAlpha(1.0f);
            level3UnlockText.setVisibility(View.GONE);
        }
    }

    private void selectLevel(int levelIndex) {
        // Check if level is unlocked
        if (levelIndex == 0 || preferencesManager.isLevelUnlocked(levelIndex + 1)) {
            soundManager.playButtonSound();

            // 🚨 Since you only have one raptor, we skip CharacterSelectionActivity
            Intent intent = new Intent(this, GameActivity.class);
            intent.putExtra("selected_level", levelIndex);
            startActivity(intent);
        } else {
            // Show locked message
            String message = "Complete previous level with 2000+ points to unlock!";
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateLevelStates();
    }
}
