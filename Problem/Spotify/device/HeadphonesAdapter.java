package Problem.Spotify.device;

import Problem.Spotify.models.Song;
import Problem.Spotify.external.HeadphonesAPI;

public class HeadphonesAdapter implements IAudioOutputDevice {
    private HeadphonesAPI headphonesApi;

    public HeadphonesAdapter(HeadphonesAPI api) {
        this.headphonesApi = api;
    }

    @Override
    public void playAudio(Song song) {
        String payload = song.getTitle() + " by " + song.getArtist();
        headphonesApi.playSoundViaJack(payload);
    }
}