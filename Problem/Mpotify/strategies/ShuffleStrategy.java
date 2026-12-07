package Problem.Mpotify.strategies;

import java.util.*;

public class ShuffleStrategy implements PlaybackStrategy{
    private List<Integer> shuffledIndices;
    private int position = 0;
    @Override 
    public void reset(int size,int curridx){
        shuffledIndices = new ArrayList<>();
        if(size==0){
            position=-1;
            return;
        }
        for(int i=0;i<size;i++){
            if(curridx!=i){
                shuffledIndices.add(i);
            }
        }
        Collections.shuffle(shuffledIndices);
        shuffledIndices.add(0,curridx);
        position=0;
    }
    @Override 
    public int nextindex(int curridx,int size){
        if(position+1==size){
            return -1;
        }
        position++;
        return shuffledIndices.get(position);
    }
    @Override 
    public int previousindex(int curridx,int size){
        if(position-1<0){
            return -1;
        }
        position--;
        return shuffledIndices.get(position);
    }
}
