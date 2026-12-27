public class TTEntry {
    public static final int EXACT = 0;
    public static final int LOWERBOUND = 1;
    public static final int UPPERBOUND = 2;



    long hash;
    int score;
    int depth;
    int bestCol;
    int flag;

    public TTEntry(long hash, int score, int depth, int bestCol, int flag) {
        this.hash = hash;
        this.score = score;
        this.depth = depth;
        this.bestCol = bestCol;
        this.flag = flag;
    }


}
