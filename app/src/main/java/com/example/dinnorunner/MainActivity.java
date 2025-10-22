package com.example.dinnorunner;



import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.example.dinnorunner.LevelSelectionActivity;
import com.example.dinnorunner.R;
import com.example.dinnorunner.SettingsActivity;
import com.example.dinnorunner.utils.PreferencesManager;
import com.example.dinnorunner.utils.SoundManager;

public class MainActivity extends Activity {
    private PreferencesManager preferencesManager;
    private SoundManager soundManager;
    private TextView highScoreText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize managers
        preferencesManager = new PreferencesManager(this);
        soundManager = new SoundManager(this);

        // Initialize UI components
        initializeViews();
        updateHighScoreDisplay();
    }

    private void initializeViews() {
        Button startGameButton = findViewById(R.id.btn_start_game);
        Button settingsButton = findViewById(R.id.btn_settings);
        Button exitButton = findViewById(R.id.btn_exit);
        highScoreText = findViewById(R.id.tv_high_score);

        startGameButton.setOnClickListener(v -> {
            soundManager.playButtonSound();
            Intent intent = new Intent(MainActivity.this, LevelSelectionActivity.class);
            startActivity(intent);
        });

        settingsButton.setOnClickListener(v -> {
            soundManager.playButtonSound();
            Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
            startActivity(intent);
        });

        exitButton.setOnClickListener(v -> {
            soundManager.playButtonSound();
            finish();
        });
    }

    private void updateHighScoreDisplay() {
        int highScore = preferencesManager.getHighScore();
        highScoreText.setText("Best Score: " + highScore);
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateHighScoreDisplay();
        soundManager.playBackgroundMusic();
    }

    @Override
    protected void onPause() {
        super.onPause();
        soundManager.pauseBackgroundMusic();
    }
}