package Problem.Mpotify.strategies;

public class RepeatOneStrategy implements PlaybackStrategy {
    @Override 
    public void reset(int size,int curridx){
       
    }
    @Override 
    public int nextindex(int curridx,int size){
        return curridx;
    }
    @Override 
    public int previousindex(int curridx,int size){
        return curridx;
    }
}
