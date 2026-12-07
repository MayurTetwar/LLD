package Problem.Mpotify.core;

public class User {
    private String id;
    private String name;
    private Player player;

    public User(String id,String name) {
        this.id=id;
        this.name=name;
        this.player=new Player();
    }
    public Player getPlayer(){
        return player;
    }
    public String getId(){
        return id;
    }
}
