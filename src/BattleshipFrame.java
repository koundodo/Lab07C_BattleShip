import javax.swing.*;
import java.awt.*;

public class BattleshipFrame extends JFrame
{
    private BattleshipCell[][] cells;
    private BattleshipGame game;

    private JTextField missCounterField;
    private JTextField strikeCounterField;
    private JTextField totalMissField;
    private JTextField totalHitField;

    private JButton playAgainButton;
    private JButton quitButton;

    public BattleshipFrame()
    {
        cells = new BattleshipCell[10][10];
        game = new BattleshipGame();

        setTitle("Battleship");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        createTitlePanel();
        createBoardPanel();
        createStatusPanel();
        createButtonPanel();

        setSize(800, 850);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void createTitlePanel()
    {
        JLabel titleLabel = new JLabel("Battleship", JLabel.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 36));
        add(titleLabel, BorderLayout.NORTH);
    }

    private void createBoardPanel()
    {
        JPanel boardPanel = new JPanel(new GridLayout(10, 10));

        for (int row = 0; row < 10; row++)
        {
            for (int col = 0; col < 10; col++)
            {
                BattleshipCell cell = new BattleshipCell(row, col);
                cell.setFont(new Font("SansSerif", Font.BOLD, 20));
                cell.setOpaque(true);
                cell.setBorderPainted(true);
                cell.setContentAreaFilled(true);
                cell.setBackground(new Color(173, 216, 230));
                cell.addActionListener(e -> handleCellClick((BattleshipCell)e.getSource()));

                cells[row][col] = cell;
                boardPanel.add(cell);
            }
        }

        add(boardPanel, BorderLayout.CENTER);
    }

    private void createStatusPanel()
    {
        JPanel statusPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        statusPanel.setBorder(BorderFactory.createTitledBorder("Status"));

        missCounterField = new JTextField("0");
        strikeCounterField = new JTextField("0");
        totalMissField = new JTextField("0");
        totalHitField = new JTextField("0");

        missCounterField.setEditable(false);
        strikeCounterField.setEditable(false);
        totalMissField.setEditable(false);
        totalHitField.setEditable(false);

        statusPanel.add(new JLabel("Miss Counter [0-5]:"));
        statusPanel.add(missCounterField);

        statusPanel.add(new JLabel("Strike Counter [0-3]:"));
        statusPanel.add(strikeCounterField);

        statusPanel.add(new JLabel("Total Misses [0-83]:"));
        statusPanel.add(totalMissField);

        statusPanel.add(new JLabel("Total Hits [0-17]:"));
        statusPanel.add(totalHitField);

        add(statusPanel, BorderLayout.EAST);
    }

    private void createButtonPanel()
    {
        JPanel buttonPanel = new JPanel();

        playAgainButton = new JButton("Play Again");
        quitButton = new JButton("Quit");

        playAgainButton.addActionListener(e -> confirmPlayAgain());
        quitButton.addActionListener(e -> confirmQuit());

        buttonPanel.add(playAgainButton);
        buttonPanel.add(quitButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void handleCellClick(BattleshipCell cell)
    {
        int result = game.fireAt(cell.getRow(), cell.getCol());

        cell.setEnabled(false);

        if (result == BattleshipGame.HIT)
        {
            cell.setText("X");
            cell.setBackground(Color.RED);
        }
        else if (result == BattleshipGame.SUNK)
        {
            cell.setText("X");
            cell.setBackground(Color.RED);
            JOptionPane.showMessageDialog(this, "You sunk a ship!");
        }
        else if (result == BattleshipGame.WIN)
        {
            cell.setText("X");
            cell.setBackground(Color.RED);
            updateStatusFields();
            JOptionPane.showMessageDialog(this, "You won! You sank all the ships!");
            promptReplayAfterGame();
            return;
        }
        else if (result == BattleshipGame.LOSS)
        {
            cell.setText("M");
            cell.setBackground(Color.YELLOW);
            updateStatusFields();
            JOptionPane.showMessageDialog(this, "You lost! You reached 3 strikes.");
            promptReplayAfterGame();
            return;
        }
        else
        {
            cell.setText("M");
            cell.setBackground(Color.YELLOW);
        }

        updateStatusFields();
    }

    private void updateStatusFields()
    {
        missCounterField.setText(String.valueOf(game.getMissCounter()));
        strikeCounterField.setText(String.valueOf(game.getStrikeCounter()));
        totalMissField.setText(String.valueOf(game.getTotalMisses()));
        totalHitField.setText(String.valueOf(game.getTotalHits()));
    }

    private void confirmPlayAgain()
    {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to start a new game?",
                "Play Again",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION)
        {
            resetGame();
        }
    }

    private void confirmQuit()
    {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to quit?",
                "Quit",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION)
        {
            System.exit(0);
        }
    }

    private void promptReplayAfterGame()
    {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Do you want to play again?",
                "Game Over",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION)
        {
            resetGame();
        }
        else
        {
            System.exit(0);
        }
    }

    private void resetGame()
    {
        game.reset();

        for (int row = 0; row < 10; row++)
        {
            for (int col = 0; col < 10; col++)
            {
                cells[row][col].setText("~");
                cells[row][col].setEnabled(true);
                cells[row][col].setBackground(new Color(173, 216, 230));
            }
        }

        updateStatusFields();
    }
}
