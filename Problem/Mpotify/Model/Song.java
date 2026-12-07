package Problem.Mpotify.Model;
import Problem.Mpotify.enums.*;

public class Song {
    private String id;
    private String title;
    private String artist;
    private String album;
    private Genre genre;

    public Song(String id,String title,String artist,String album,Genre genre){
        this.id=id;
        this.title=title;
        this.artist=artist;
        this.album=album;
        this.genre=genre;
    }
    public String getId(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public String getAlbum(){
        return album;
    }
    public String getArtist(){
        return artist;
    }
}
