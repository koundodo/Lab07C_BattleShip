public class BattleshipGame
{
    public static final int MISS = 0;
    public static final int HIT = 1;
    public static final int SUNK = 2;
    public static final int WIN = 3;
    public static final int LOSS = 4;

    private BattleshipBoard board;

    private int missCounter;
    private int strikeCounter;
    private int totalMisses;
    private int totalHits;

    private final int totalShipCells = 17;

    public BattleshipGame()
    {
        board = new BattleshipBoard();
        missCounter = 0;
        strikeCounter = 0;
        totalMisses = 0;
        totalHits = 0;
    }

    public int fireAt(int row, int col)
    {
        Ship ship = board.fireAt(row, col);

        if (ship != null)
        {
            totalHits++;
            missCounter = 0;

            if (totalHits == totalShipCells)
            {
                return WIN;
            }

            if (ship.isSunk())
            {
                return SUNK;
            }

            return HIT;
        }
        else
        {
            missCounter++;
            totalMisses++;

            if (missCounter == 5)
            {
                strikeCounter++;
                missCounter = 0;
            }

            if (strikeCounter == 3)
            {
                return LOSS;
            }

            return MISS;
        }
    }

    public void reset()
    {
        board.reset();
        missCounter = 0;
        strikeCounter = 0;
        totalMisses = 0;
        totalHits = 0;
    }

    public int getMissCounter()
    {
        return missCounter;
    }

    public int getStrikeCounter()
    {
        return strikeCounter;
    }

    public int getTotalMisses()
    {
        return totalMisses;
    }

    public int getTotalHits()
    {
        return totalHits;
    }
}
