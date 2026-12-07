package Problem.Mpotify.core;

import Problem.Mpotify.Model.*;
import java.util.*;

public class PlaylistManager {
    private static PlaylistManager playlistManager;
    private Map<String, Map<String, Playlist>> map;
    private PlaylistManager(){
        map=new HashMap<>();
    }
    public static PlaylistManager getInstance(){
        if(playlistManager==null){
            playlistManager=new PlaylistManager();
        }
        return playlistManager;
    }
    public void createPlaylist(String userid, String name) {
        map.putIfAbsent(userid, new HashMap<>());
        Map<String, Playlist> playlists = map.get(userid);
        if (playlists.containsKey(name)) {
            throw new IllegalArgumentException(
                "Playlist already exists"
            );
        }
        playlists.put(name, new Playlist(name, userid));
    }
    public void renamePlayList(String userid,String playlistName,String newname){
        Playlist pl=map.get(userid).get(playlistName);
        pl.setName(newname);
    }
    public void addSong(String userid,String playlistName,Song song){
        Playlist pl=map.get(userid).get(playlistName);
        pl.addSong(song);
    }
    public void removeSong(String userid,String playlistName,String songname){
        Playlist pl=map.get(userid).get(playlistName);
        pl.removeSong(songname);
    }
    public Playlist getPlaylist(String userid,String playlistName){
        Playlist pl=map.get(userid).get(playlistName);
        return pl;
    }
    public List<Playlist> getAllPlaylist(String userid){
        List<Playlist> list=new ArrayList<>(map.get(userid).values());
        return list;
    }
}
