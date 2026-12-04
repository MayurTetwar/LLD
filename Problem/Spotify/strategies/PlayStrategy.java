package Problem.Spotify.strategies;

import Problem.Spotify.models.Playlist;
import Problem.Spotify.models.Song;

public interface PlayStrategy {
    void setPlaylist(Playlist playlist);
    Song next();
    boolean hasNext();
    Song previous();
    boolean hasPrevious();
    default void addToNext(Song song) {}
}