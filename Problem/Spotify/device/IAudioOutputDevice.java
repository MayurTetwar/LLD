package Problem.Spotify.device;

import Problem.Spotify.models.Song;

public interface IAudioOutputDevice {
    void playAudio(Song song);
}