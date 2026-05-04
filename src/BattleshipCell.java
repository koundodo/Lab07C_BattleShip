import javax.swing.*;

public class BattleshipCell extends JButton
{
    private int row;
    private int col;

    public BattleshipCell(int row, int col)
    {
        this.row = row;
        this.col = col;
        setText("~");
    }

    public int getRow()
    {
        return row;
    }

    public int getCol()
    {
        return col;
    }
}
