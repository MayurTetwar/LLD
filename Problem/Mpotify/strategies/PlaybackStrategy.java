package Problem.Mpotify.strategies;

public interface PlaybackStrategy {
    public void reset(int size,int curridx);
    public int nextindex(int curridx,int size);
    public int previousindex(int curridx,int size);
}
