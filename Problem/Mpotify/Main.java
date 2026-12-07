package Problem.Mpotify;

import Problem.Mpotify.core.User;
import Problem.Mpotify.enums.Genre;
import Problem.Mpotify.enums.PlaybackMode;

public class Main {
    public static void main(String[] args) {

        Application_Facade app =
            Application_Facade.getInstance();

        // Register users
        app.addUser(new User("U1", "Rahul"));
        app.addUser(new User("U2", "Rohan"));

        // Add songs
        app.addSong("S1", "Song A", "Artist A",
                    "Album A", Genre.POP);

        app.addSong("S2", "Song B", "Artist B",
                    "Album A", Genre.POP);

        // Create playlists with the same name
        app.addPlaylist("U1", "Favorites");
        app.addPlaylist("U2", "Favorites");

        // Add songs
        app.addSongToPlaylist("U1", "Favorites", "S1");
        app.addSongToPlaylist("U1", "Favorites", "S2");

        app.addSongToPlaylist("U2", "Favorites", "S2");

        // Playback
        app.playPlaylist("U1", "Favorites");

        app.next("U1");

        app.pause("U1");

        app.resume("U1");

        app.setPlayback("U1", PlaybackMode.REPEAT_ALL);

        app.next("U1");

        app.playPlaylist("U2", "Favorites");    
    }
}
