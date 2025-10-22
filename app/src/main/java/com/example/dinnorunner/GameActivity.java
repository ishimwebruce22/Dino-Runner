package com.example.dinnorunner;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import com.example.dinnorunner.models.Character;
import com.example.dinnorunner.models.Level;

public class GameActivity extends AppCompatActivity {

    private GameView gameView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ============================
        // STEP 1: Get data from Intent (if passed from selection screens)
        // ============================
        Intent intent = getIntent();
        String levelName = intent.getStringExtra("LEVEL_NAME");
        int levelBg = intent.getIntExtra("LEVEL_BG", R.drawable.bg_desert);
        int[] levelObstacles = intent.getIntArrayExtra("LEVEL_OBSTACLES");
        int levelTextColor = intent.getIntExtra("LEVEL_TEXT_COLOR", 0xFFFFFFFF);

        String characterName = intent.getStringExtra("CHAR_NAME");
        int runResId = intent.getIntExtra("CHAR_RUN", R.drawable.raptor_run);
        int jumpResId = intent.getIntExtra("CHAR_JUMP", R.drawable.raptor_jump);
        int deadResId = intent.getIntExtra("CHAR_DEAD", R.drawable.raptor_dead);

        // ============================
        // STEP 2: Build Level + Character
        // ============================
        Level level = new Level(levelName, levelBg, levelObstacles, levelTextColor);

        Character selectedCharacter = new Character(
                characterName,
                runResId,
                jumpResId,
                deadResId
        );

        // ============================
        // STEP 3: Pass them to GameView
        // ============================
        gameView = new GameView(this, level, selectedCharacter);
        setContentView(gameView);
    }

    // ============================
    // Handle lifecycle events
    // ============================

    @Override
    protected void onPause() {
        super.onPause();
        if (gameView != null) {
            gameView.pauseGame();  // Stop game loop when activity pauses
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (gameView != null) {
            gameView.resumeGame(); // Resume game loop when activity resumes
        }
    }
}
