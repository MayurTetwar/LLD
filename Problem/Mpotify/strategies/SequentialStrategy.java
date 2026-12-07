package Problem.Mpotify.strategies;

public class SequentialStrategy implements PlaybackStrategy {
    @Override 
    public void reset(int idx,int curridx){

    }
    @Override 
    public int nextindex(int curridx,int size){
        if(curridx+1==size){
            return -1;
        }
        return curridx+1;
    }
    @Override 
    public int previousindex(int curridx,int size){
        if(curridx-1<0){
            return -1;
        }
        return curridx-1;
    }
}
