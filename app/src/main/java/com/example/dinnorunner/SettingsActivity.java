package com.example.dinnorunner;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;
import com.example.dinnorunner.utils.PreferencesManager;
import com.example.dinnorunner.utils.SoundManager;

public class SettingsActivity extends Activity {
    private PreferencesManager preferencesManager;
    private SoundManager soundManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        preferencesManager = new PreferencesManager(this);
        soundManager = new SoundManager(this);

        initializeViews();
    }

    private void initializeViews() {
        Switch soundSwitch = findViewById(R.id.switch_sound);
        Switch musicSwitch = findViewById(R.id.switch_music);
        Button backButton = findViewById(R.id.btn_back);

        // Set current states
        soundSwitch.setChecked(preferencesManager.isSoundEnabled());
        musicSwitch.setChecked(preferencesManager.isMusicEnabled());

        // Set listeners
        soundSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            preferencesManager.setSoundEnabled(isChecked);
            if (isChecked) {
                soundManager.playButtonSound();
            }
        });

        musicSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            preferencesManager.setMusicEnabled(isChecked);
            if (isChecked) {
                soundManager.playBackgroundMusic();
            } else {
                soundManager.pauseBackgroundMusic();
            }
        });

        backButton.setOnClickListener(v -> {
            soundManager.playButtonSound();
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (preferencesManager.isMusicEnabled()) {
            soundManager.playBackgroundMusic();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        soundManager.pauseBackgroundMusic();
    }
}