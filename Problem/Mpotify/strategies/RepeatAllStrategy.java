package Problem.Mpotify.strategies;

public class RepeatAllStrategy implements PlaybackStrategy {
    
    @Override 
    public void reset(int idx,int curridx){

    }
    @Override 
    public int nextindex(int curridx,int size){
        return (curridx + 1) % size;
    }
    @Override 
    public int previousindex(int curridx,int size){
        return (curridx - 1 + size) % size;
    }
}
