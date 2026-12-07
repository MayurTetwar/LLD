package Problem.Mpotify.core;

import Problem.Mpotify.Model.Song;
import Problem.Mpotify.enums.PlaybackMode;
import Problem.Mpotify.enums.PlayerState;
import Problem.Mpotify.strategies.*;
import java.util.ArrayList;
import java.util.List;

public class Player {
    private List<Song> songs;
    private int curridx;
    private PlayerState state;
    private PlaybackStrategy strategy;

    public Player() {
        curridx=-1; 
        songs=new ArrayList<>();
        state=PlayerState.STOPPED;
        strategy=new SequentialStrategy();
    }
    public void loadSongs(List<Song> songsList){
        if (songsList == null || songsList.isEmpty()) {
            throw new IllegalArgumentException("No songs available");
        }
        songs=new ArrayList<>(songsList);
        curridx=0;
        strategy.reset(songs.size(), curridx);
    }
    public void setStrategy(PlaybackMode mode){
        strategy = switch (mode) {
            case PlaybackMode.REPEAT_ALL -> new RepeatAllStrategy();
            case PlaybackMode.SEQUENTIAL -> new SequentialStrategy();
            case PlaybackMode.SHUFFLE -> new ShuffleStrategy();
            default -> new RepeatOneStrategy();
        };
        if(!songs.isEmpty() && curridx!=-1){
            strategy.reset(songs.size(), curridx);
        }
        System.out.println("Playback mode changed to: " + mode);
    }
    public Song getCurrentSong(){
        if (curridx < 0 || curridx >= songs.size()) {
            throw new IllegalStateException("No active song");
        }
        return songs.get(curridx);
    }
    private void playCurrentSong() {
        Song song = getCurrentSong();
        state = PlayerState.PLAYING;
        System.out.println(
            "Now playing: " + song.getTitle()
            + " by " + song.getArtist()
        );
    }
    public void play(List<Song> songs){
        if (songs == null) {
            throw new IllegalArgumentException("Invalid song");
        }
        loadSongs(songs);
        playCurrentSong();
    }
    public void pause(){
        if (state != PlayerState.PLAYING) {
            throw new IllegalStateException("Nothing is playing");
        }
        state = PlayerState.PAUSED;
        System.out.println(
            "Paused: " + getCurrentSong().getTitle()
        );
    }
    public void stop(){
        state = PlayerState.STOPPED;
        curridx = -1;
        songs.clear();
        System.out.println("Playback stopped");
    }
    public void resume(){
        if (state != PlayerState.PAUSED) {
            throw new IllegalStateException("No paused song");
        }
        state = PlayerState.PLAYING;
        System.out.println(
            "Resumed: " + getCurrentSong().getTitle()
        );
    }
    public void next(){
        if (songs.isEmpty() || curridx == -1) {
            throw new IllegalStateException("No active playback");
        }
        int nextidx=strategy.nextindex(curridx,songs.size());
        if(nextidx==-1){
            System.out.println("Playback completed");
            stop();
            return;
        }
        curridx=nextidx;
        playCurrentSong();
    }
    public void previous(){
        if (songs.isEmpty() || curridx == -1) {
            throw new IllegalStateException("No active playback");
        }
        int prevIdx = strategy.previousindex(
            curridx, songs.size()
        );
        if (prevIdx == -1) {
            System.out.println("There is no previous song");
            return;
        }
        curridx = prevIdx;
        playCurrentSong();
    }
}
