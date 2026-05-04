import java.util.Random;

public class BattleshipBoard
{
    private Ship[][] board;
    private boolean[][] fired;
    private Random random;

    public BattleshipBoard()
    {
        board = new Ship[10][10];
        fired = new boolean[10][10];
        random = new Random();
        placeShips();
    }

    public void reset()
    {
        board = new Ship[10][10];
        fired = new boolean[10][10];
        placeShips();
    }

    private void placeShips()
    {
        int[] shipSizes = {5, 4, 3, 3, 2};

        for (int size : shipSizes)
        {
            boolean placed = false;

            while (!placed)
            {
                int row = random.nextInt(10);
                int col = random.nextInt(10);
                boolean horizontal = random.nextBoolean();

                if (canPlaceShip(row, col, size, horizontal))
                {
                    Ship ship = new Ship(size);
                    placeShip(row, col, size, horizontal, ship);
                    placed = true;
                }
            }
        }
    }

    private boolean canPlaceShip(int row, int col, int size, boolean horizontal)
    {
        if (horizontal)
        {
            if (col + size > 10)
            {
                return false;
            }

            for (int c = col; c < col + size; c++)
            {
                if (board[row][c] != null)
                {
                    return false;
                }
            }
        }
        else
        {
            if (row + size > 10)
            {
                return false;
            }

            for (int r = row; r < row + size; r++)
            {
                if (board[r][col] != null)
                {
                    return false;
                }
            }
        }

        return true;
    }

    private void placeShip(int row, int col, int size, boolean horizontal, Ship ship)
    {
        if (horizontal)
        {
            for (int c = col; c < col + size; c++)
            {
                board[row][c] = ship;
            }
        }
        else
        {
            for (int r = row; r < row + size; r++)
            {
                board[r][col] = ship;
            }
        }
    }

    public boolean wasFiredAt(int row, int col)
    {
        return fired[row][col];
    }

    public Ship fireAt(int row, int col)
    {
        fired[row][col] = true;

        if (board[row][col] != null)
        {
            board[row][col].hit();
            return board[row][col];
        }

        return null;
    }
}
