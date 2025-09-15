import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import javax.swing.*;

public class AppleGameGUI extends JFrame implements ActionListener {

    private static final int BOARD_SIZE = 10;
    private final int[][] board = new int[BOARD_SIZE][BOARD_SIZE];
    private final JButton[][] buttons = new JButton[BOARD_SIZE][BOARD_SIZE];
    private final Random random = new Random();
    private JLabel statusLabel;

    private JButton firstButton = null;
    private int firstX, firstY;

    public AppleGameGUI() {
        setTitle("Apple Game");
        setSize(800, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        initializeBoard();
        setupUI();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = random.nextInt(9) + 1;
            }
        }
    }

    private void setupUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Status Label
        statusLabel = new JLabel("Select the first cell.", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Serif", Font.BOLD, 20));
        mainPanel.add(statusLabel, BorderLayout.NORTH);

        // Game Board Panel
        JPanel boardPanel = new JPanel(new GridLayout(BOARD_SIZE + 1, BOARD_SIZE + 1));
        mainPanel.add(boardPanel, BorderLayout.CENTER);

        // Add headers
        boardPanel.add(new JLabel("")); // Top-left corner
        for (int i = 0; i < BOARD_SIZE; i++) {
            boardPanel.add(new JLabel(String.valueOf(i), SwingConstants.CENTER));
        }

        for (int i = 0; i < BOARD_SIZE; i++) {
            boardPanel.add(new JLabel(String.valueOf((char)('A' + i)), SwingConstants.CENTER));
            for (int j = 0; j < BOARD_SIZE; j++) {
                buttons[i][j] = new JButton(String.valueOf(board[i][j]));
                buttons[i][j].setFont(new Font("Serif", Font.BOLD, 24));
                buttons[i][j].addActionListener(this);
                buttons[i][j].setActionCommand(i + "," + j);
                boardPanel.add(buttons[i][j]);
            }
        }
        
        add(mainPanel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        String[] parts = command.split(",");
        int y = Integer.parseInt(parts[0]);
        int x = Integer.parseInt(parts[1]);

        JButton clickedButton = buttons[y][x];

        if (firstButton == null) {
            // First selection
            firstButton = clickedButton;
            firstX = x;
            firstY = y;
            firstButton.setBackground(Color.ORANGE);
            statusLabel.setText("Selected (" + x + ", " + (char)('A' + y) + "). Select the second cell.");
        } else {
            // Second selection
            if (firstButton == clickedButton) {
                // Deselected the same button
                firstButton.setBackground(null);
                firstButton = null;
                statusLabel.setText("Selection cancelled. Select the first cell.");
                return;
            }

            int secondX = x;
            int secondY = y;

            if (board[firstY][firstX] + board[secondY][secondX] == 10) {
                // Match found
                board[firstY][firstX] = 0;
                board[secondY][secondX] = 0;

                firstButton.setText("");
                firstButton.setEnabled(false);
                firstButton.setBackground(Color.LIGHT_GRAY);

                clickedButton.setText("");
                clickedButton.setEnabled(false);
                clickedButton.setBackground(Color.LIGHT_GRAY);
                
                statusLabel.setText("Success! Cells cleared. Select the first cell.");

            } else {
                // No match
                statusLabel.setText("No match. Sum is not 10. Try again.");
                firstButton.setBackground(null); // Reset color
            }
            
            // Reset selection
            firstButton = null;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AppleGameGUI::new);
    }
}
