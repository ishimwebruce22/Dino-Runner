package com.example.dinnorunner.utils;



import android.content.Context;
import android.media.MediaPlayer;
import android.media.SoundPool;
import android.media.AudioAttributes;
import com.example.dinnorunner.R;

public class SoundManager {
    private Context context;
    private MediaPlayer backgroundMusic;
    private SoundPool soundPool;
    private PreferencesManager preferencesManager;

    private int jumpSoundId;
    private int gameOverSoundId;
    private int buttonSoundId;

    public SoundManager(Context context) {
        this.context = context;
        this.preferencesManager = new PreferencesManager(context);

        initializeSoundPool();
        initializeBackgroundMusic();
        loadSounds();
    }

    private void initializeSoundPool() {
        AudioAttributes audioAttributes = new AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build();

        soundPool = new SoundPool.Builder()
                .setMaxStreams(6)
                .setAudioAttributes(audioAttributes)
                .build();
    }

    private void initializeBackgroundMusic() {
        backgroundMusic = MediaPlayer.create(context, R.raw.background_music);
        backgroundMusic.setLooping(true);
        backgroundMusic.setVolume(0.5f, 0.5f);
    }

    private void loadSounds() {
        jumpSoundId = soundPool.load(context, R.raw.jump_sound, 1);
        gameOverSoundId = soundPool.load(context, R.raw.game_over_sound, 1);
        buttonSoundId = soundPool.load(context, R.raw.button_sound, 1);
    }

    public void playBackgroundMusic() {
        if (preferencesManager.isMusicEnabled() && backgroundMusic != null) {
            if (!backgroundMusic.isPlaying()) {
                backgroundMusic.start();
            }
        }
    }

    public void pauseBackgroundMusic() {
        if (backgroundMusic != null && backgroundMusic.isPlaying()) {
            backgroundMusic.pause();
        }
    }

    public void playJumpSound() {
        if (preferencesManager.isSoundEnabled()) {
            soundPool.play(jumpSoundId, 1, 1, 0, 0, 1);
        }
    }

    public void playGameOverSound() {
        if (preferencesManager.isSoundEnabled()) {
            soundPool.play(gameOverSoundId, 1, 1, 0, 0, 1);
        }
    }

    public void playButtonSound() {
        if (preferencesManager.isSoundEnabled()) {
            soundPool.play(buttonSoundId, 1, 1, 0, 0, 1);
        }
    }

    public void release() {
        if (backgroundMusic != null) {
            backgroundMusic.release();
            backgroundMusic = null;
        }
        if (soundPool != null) {
            soundPool.release();
            soundPool = null;
        }
    }
}
