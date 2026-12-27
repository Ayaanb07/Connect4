import java.util.Random;
public class TranspositionTable {

    TTEntry[] table = new TTEntry[10000];
    long[][] zobrist = new long[2][42];
    long sideToMoveKey;


    public TranspositionTable() {
        initializeZobrist();
    }

    public void initializeZobrist() {
        Random random = new Random();
        sideToMoveKey = random.nextLong();
        for (int player = 0; player < 2; player++) {
            for (int position = 0; position < 42; position++) {
                zobrist[player][position] = random.nextLong();
            }
        }
    }


    public void store (TTEntry ttentry)
    {

        int index = (int) Math.floorMod(ttentry.hash, table.length);
        table[index] = ttentry;
    }

    public TTEntry lookup(long hash)
    {


        int index = (int) Math.floorMod(hash, table.length);
        TTEntry entry = table[index];

        if (entry != null && hash == entry.hash)
        {
            return entry;
        }

        return null;
    }

    public long hashBoard(Board board, int playerToMove)
    {
        long hash = 0;
        int position =0;
        for (int r = 0; r < 6; r++)
        {
            for (int c = 0; c < 7; c++)
            {
                  if(board.getCell(r, c) != 0)
                  {
                        position = r * 7 + c;
                        hash ^= zobrist[board.getCell(r, c) - 1][position];
                  }

            }

        }
        if (playerToMove == 2)
        {
            hash ^= sideToMoveKey;
        }
        return hash;
    }
}