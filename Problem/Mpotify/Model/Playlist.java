package Problem.Mpotify.Model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Playlist {
    private String id;
    private String name;
    private String ownerid;
    private List<Song> songs;

    public Playlist(String name,String ownerid){
        songs=new ArrayList<>();
        this.id=UUID.randomUUID().toString(); 
        this.name=name;
        this.ownerid=ownerid;
    }
    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getOwnerid(){
        return ownerid;
    }
    public void setName(String name){
        this.name=name;
    }
    public void addSong(Song song){
        if(songs.contains(song)){
            System.out.println("Song is already present in playlist");
            return;
        }
        songs.add(song);
    }
    public void removeSong(String songID){
        int idx=-1;
        for(int i=0;i<songs.size();i++){
            if(songs.get(i).getId().equals(songID)){
                idx=i;
                break;
            }
        }
        songs.remove(idx);
    }
    public List<Song> getSongs(){
        return songs;
    }
}
