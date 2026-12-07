package Problem.Mpotify;

import Problem.Mpotify.Model.Playlist;
import Problem.Mpotify.Model.Song;
import Problem.Mpotify.core.*;
import Problem.Mpotify.enums.*;
import java.util.*;

public class Application_Facade {

    private static Application_Facade apl;

    private Library library;
    private PlaylistManager playlistManager;
    private Map<String, User> map;

    private Application_Facade() {
        library = Library.getInstance();
        playlistManager = PlaylistManager.getInstance();
        map = new HashMap<>();
    }

    public static Application_Facade getInstance() {
        if (apl == null) {
            apl = new Application_Facade();
        }
        return apl;
    }

    // =========================
    // User Management
    // =========================

    public void addUser(User user) {

        if (map.containsKey(user.getId())) {
            throw new IllegalArgumentException(
                "User already exists"
            );
        }

        map.put(user.getId(), user);
    }

    private User getUser(String userId) {

        User user = map.get(userId);

        if (user == null) {
            throw new IllegalArgumentException(
                "Unavailable user"
            );
        }

        return user;
    }

    private Player getPlayerByuserId(String userId) {
        return getUser(userId).getPlayer();
    }

    // =========================
    // Library Management
    // =========================

    public void addSong(
        String id,
        String title,
        String artist,
        String album,
        Genre genre
    ) {
        library.addSong(
            new Song(id, title, artist, album, genre)
        );
    }

    public List<Song> searchSong(
        SearchType searchType, String query
    ) {

        return switch (searchType) {
            case BYALBUM -> library.getSongByAlbum(query);
            case BYTITLE -> library.getSongByTitle(query);
            case BYARTIST -> library.getSongByArtist(query);
            default -> List.of(library.getSong(query));
        };
    }

    // =========================
    // Playlist Management
    // =========================

    public void addPlaylist(String userid, String name) {

        getUser(userid);

        playlistManager.createPlaylist(userid, name);
    }

    public void renamePlaylist(
        String userid, String name, String newname
    ) {
        playlistManager.renamePlayList(
            userid, name, newname
        );
    }

    public void addSongToPlaylist(
        String userid, String name, String songid
    ) {

        Song song = library.getSong(songid);

        playlistManager.addSong(userid, name, song);
    }

    public void removeSongFromPlaylist(
        String userid, String name, String songid
    ) {

        playlistManager.removeSong(userid, name, songid);
    }

    public List<Playlist> getAllPlaylists(String userid) {

        getUser(userid);

        return playlistManager.getAllPlaylist(userid);
    }

    // =========================
    // Playback Management
    // =========================

    public void playSong(String userId, String songId) {
        Player player = getPlayerByuserId(userId);
        player.play(List.of(library.getSong(songId)));
    }

    public void playPlaylist(String userId, String name) {
        Player player = getPlayerByuserId(userId);
        Playlist playlist =
            playlistManager.getPlaylist(userId, name);
        player.play(playlist.getSongs());
    }

    public void playAlbum(String userId, String albumName) {
        Player player = getPlayerByuserId(userId);
        player.play(library.getSongByAlbum(albumName));
    }

    public void setPlayback(String userId, PlaybackMode mode) {
        getPlayerByuserId(userId).setStrategy(mode);
    }

    public void pause(String userId) {
        getPlayerByuserId(userId).pause();
    }

    public void resume(String userId) {
        getPlayerByuserId(userId).resume();
    }

    public void next(String userId) {
        getPlayerByuserId(userId).next();
    }

    public void previous(String userId) {
        getPlayerByuserId(userId).previous();
    }

    public void stop(String userId) {
        getPlayerByuserId(userId).stop();
    }
}
