import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class MusicPlayer {
    private Clip clip;
    private Playlist playlist;

    public MusicPlayer(Playlist playlist) {
        this.playlist = playlist;
    }

    public void playCurrent() {
        stop();
        File song = playlist.getCurrentSong();
        if (song == null) {
            System.out.println("⚠ No songs available to play!");
            return;
        }

        try {
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(song);
            clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
            System.out.println("▶ Playing: " + song.getName());
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println("❌ Error playing song: " + e.getMessage());
        }
    }

    public void nextSong() {
        stop();
        playlist.nextSong();
        playCurrent();
    }

    public void prevSong() {
        stop();
        playlist.prevSong();
        playCurrent();
    }

    public void replaySong() {
        playCurrent();
    }

    public void shuffleSong() {
        stop();
        playlist.shuffle();
        playCurrent();
    }

    public void stop() {
        if (clip != null && clip.isRunning()) {
            clip.stop();
            clip.close();
            System.out.println("⏹ Stopped.");
        }
    }
}
