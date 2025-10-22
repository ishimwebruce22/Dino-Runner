package com.example.dinnorunner;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.dinnorunner.utils.SoundManager;

public class CharacterSelectionActivity extends Activity {
    private SoundManager soundManager;
    private int selectedCharacterIndex = 0;
    private int selectedLevelIndex;

    // ============================
    // Character Data (replace with your spritesheets)
    // ============================
    private String[] characterNames = {"Green Raptor", "Red Raptor"};

    // Preview images for selection screen
    private int[] characterPreviewImages = {
            R.drawable.raptor_idle

    };

    // Full sprite sheets for GameActivity
    private int[] runSprites = {
            R.drawable.raptor_run
    };

    private int[] jumpSprites = {
            R.drawable.raptor_jump
    };

    private int[] deadSprites = {
            R.drawable.raptor_dead
    };

    private ImageView characterImage;
    private TextView characterName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_character_selection);

        soundManager = new SoundManager(this);

        // Get the selected level index from LevelSelectionActivity
        selectedLevelIndex = getIntent().getIntExtra("selected_level", 0);

        initializeViews();
        updateCharacterDisplay();
    }

    private void initializeViews() {
        characterImage = findViewById(R.id.iv_character);
        characterName = findViewById(R.id.tv_character_name);

        Button prevButton = findViewById(R.id.btn_prev_character);
        Button nextButton = findViewById(R.id.btn_next_character);
        Button startButton = findViewById(R.id.btn_start_game);
        Button backButton = findViewById(R.id.btn_back);

        prevButton.setOnClickListener(v -> {
            soundManager.playButtonSound();
            selectedCharacterIndex = (selectedCharacterIndex - 1 + characterNames.length) % characterNames.length;
            updateCharacterDisplay();
        });

        nextButton.setOnClickListener(v -> {
            soundManager.playButtonSound();
            selectedCharacterIndex = (selectedCharacterIndex + 1) % characterNames.length;
            updateCharacterDisplay();
        });

        startButton.setOnClickListener(v -> {
            soundManager.playButtonSound();
            startGame();
        });

        backButton.setOnClickListener(v -> {
            soundManager.playButtonSound();
            finish();
        });
    }

    private void updateCharacterDisplay() {
        characterImage.setImageResource(characterPreviewImages[selectedCharacterIndex]);
        characterName.setText(characterNames[selectedCharacterIndex]);
    }

    private void startGame() {
        Intent intent = new Intent(this, GameActivity.class);

        // Pass level info
        intent.putExtra("selected_level", selectedLevelIndex);

        // Pass full character info
        intent.putExtra("CHAR_NAME", characterNames[selectedCharacterIndex]);
        intent.putExtra("CHAR_RUN", runSprites[selectedCharacterIndex]);
        intent.putExtra("CHAR_JUMP", jumpSprites[selectedCharacterIndex]);
        intent.putExtra("CHAR_DEAD", deadSprites[selectedCharacterIndex]);

        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        soundManager.playBackgroundMusic();
    }

    @Override
    protected void onPause() {
        super.onPause();
        soundManager.pauseBackgroundMusic();
    }
}
