package com.xy;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

public final class SoundManager {

    public static int volumeLevel;
    private static int currentSoundId;
    private static int requestedSoundId;
    private static byte[][] soundData;
    private static Player mediaPlayer;

    public final void loadAllSounds() {
        soundData = new byte[GameConfig.soundFiles.length][];
        try {
            for (int i = 0; i < GameConfig.soundFiles.length; ++i) {
                if (GameConfig.soundFiles[i].equals("")) {
                    continue;
                }
                SoundManager.soundData[i] = SoundManager.loadSoundData(GameConfig.resourcePath + GameConfig.soundFiles[i]);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static byte[] loadSoundData(String path) {
        try {
            int i;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            InputStream is = Main.instance.getClass().getResourceAsStream(path);
            while ((i = is.read()) != -1) {
                byteArrayOutputStream.write(i);
            }
            is.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void stopCurrentSound() {
        try {
            if (mediaPlayer == null) {
                return;
            }
            int state = mediaPlayer.getState();
            if (state == 400 || state == 200 || state == 300) {
                mediaPlayer.stop();
                mediaPlayer.deallocate();
                currentSoundId = -1;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void playSound(int soundId, int loopCount) {
        try {
            if (soundId == -1 || volumeLevel == 0) {
                return;
            }
            requestedSoundId = soundId;
            if (requestedSoundId != currentSoundId) {
                if (mediaPlayer != null) {
                    SoundManager.stopCurrentSound();
                }
                soundId = requestedSoundId;
                try {
                    mediaPlayer = null;
                    if (soundId != -1 && !GameConfig.soundFiles[soundId].equals("") && soundData[soundId] != null) {
                    String extension = GameConfig.soundFiles[soundId].substring(GameConfig.soundFiles[soundId].indexOf(".") + 1);
                    if (extension.equals("mid")) {
                        mediaPlayer = Manager.createPlayer(new ByteArrayInputStream(soundData[soundId]), "audio/midi");
                    } else if (extension.equals("wav")) {
                        mediaPlayer = Manager.createPlayer(new ByteArrayInputStream(soundData[soundId]), "audio/x-wav");
                        }
                        mediaPlayer.realize();
                        System.gc();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (mediaPlayer != null) {
                    mediaPlayer.prefetch();
                    mediaPlayer.setLoopCount(loopCount);
                    VolumeControl volumeControl = (VolumeControl) mediaPlayer.getControl("VolumeControl");
                    if (volumeControl != null) {
                        switch (volumeLevel) {
                            case 0:
                                volumeControl.setLevel(0);
                                break;
                            case 1:
                                volumeControl.setLevel(20);
                                break;
                            case 2:
                                volumeControl.setLevel(50);
                                break;
                            case 3:
                                volumeControl.setLevel(80);
                                break;
                        }
                    }
                }
            } else {
                return;
            }
            if (mediaPlayer != null) {
                mediaPlayer.start();
            }
            currentSoundId = requestedSoundId;
        } catch (Exception e) {
            e.printStackTrace();
            GameCanvas.debugText = e.getMessage();
        }
    }

    static {
        currentSoundId = -1;
        requestedSoundId = -1;
    }
}