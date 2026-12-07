package Problem.Mpotify.core;
import Problem.Mpotify.Model.Song;
import java.util.*;

public class Library {
    private static Library library;
    private Map<String,Song> map;
    private Library() {
        map=new HashMap<>();
    }
    public static Library getInstance(){
        if(library==null){
            library=new Library();
        }
        return library;
    }
    public void addSong(Song song){
        if(map.containsKey(song.getId())){
            throw new IllegalArgumentException("Song already exist");
        }
        map.put(song.getId(),song);
    }
    public Song getSong(String songId){
        if(!map.containsKey(songId)){
            throw new IllegalStateException("Song not found");
        }
        return map.get(songId);
    }
    public List<Song> getSongByAlbum(String album){
        List<Song> songs=new ArrayList<>();
        for(Song song:map.values()){
            if(song.getAlbum().equals(album)){
                songs.add(song);
            }
        }
        return songs;
    }
    public List<Song> getSongByTitle(String title){
        List<Song> songs=new ArrayList<>();
        for(Song song:map.values()){
            if(song.getTitle().equals(title)){
                songs.add(song);
            }
        }
        return songs;
    }
    public List<Song> getSongByArtist(String artist){
        List<Song> songs=new ArrayList<>();
        for(Song song:map.values()){
            if(song.getArtist().equals(artist)){
                songs.add(song);
            }
        }
        return songs;
    }
}
