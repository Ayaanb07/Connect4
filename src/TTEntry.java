public class TTEntry {
    long hash;
    int score;
    int depth;
    int bestCol;

    public TTEntry(long hash, int score, int depth, int bestCol) {
        this.hash = hash;
        this.score = score;
        this.depth = depth;
        this.bestCol = bestCol;
    }


}
