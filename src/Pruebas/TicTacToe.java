
package Pruebas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToe extends JFrame {
    private JButton[][] buttons;
    private char[][] board;
    private char currentPlayer;
    private JTextField playerXField, playerOField;
    private JLabel statusLabel;

    public TicTacToe() {
        super("Tic-Tac-Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 300);
        setLayout(new BorderLayout());

        initializeGame();
        initializeUI();

        setVisible(true);
    }

    private void initializeGame() {
        board = new char[3][3];
        currentPlayer = 'X';
    }

    private void initializeUI() {
        JPanel boardPanel = new JPanel(new GridLayout(3, 3));
        buttons = new JButton[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j] = new JButton("");
                buttons[i][j].setFont(new Font("Arial", Font.PLAIN, 40));
                buttons[i][j].addActionListener(new ButtonClickListener(i, j));
                boardPanel.add(buttons[i][j]);
            }
        }

        add(boardPanel, BorderLayout.CENTER);

        JPanel infoPanel = new JPanel(new GridLayout(4, 1));

        playerXField = new JTextField("Player X");
        playerOField = new JTextField("Player O");
        statusLabel = new JLabel("Current player: " + currentPlayer);

        infoPanel.add(playerXField);
        infoPanel.add(playerOField);
        infoPanel.add(statusLabel);

        JButton restartButton = new JButton("Restart Game");
        restartButton.addActionListener(e -> restartGame());

        infoPanel.add(restartButton);

        add(infoPanel, BorderLayout.EAST);
    }

    private void restartGame() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setText("");
                board[i][j] = '\0';
            }
        }

        currentPlayer = 'X';
        updateStatusLabel();
    }

    private void updateStatusLabel() {
        statusLabel.setText("Current player: " + currentPlayer);
    }

    private class ButtonClickListener implements ActionListener {
        private int row, col;

        public ButtonClickListener(int row, int col) {
            this.row = row;
            this.col = col;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (board[row][col] == '\0') {
                board[row][col] = currentPlayer;
                buttons[row][col].setText(String.valueOf(currentPlayer));

                if (checkWinner()) {
                    JOptionPane.showMessageDialog(null, "Player " + currentPlayer + " wins!");
                    restartGame();
                } else if (isBoardFull()) {
                    JOptionPane.showMessageDialog(null, "It's a tie!");
                    restartGame();
                } else {
                    currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
                    updateStatusLabel();
                }
            } else {
                JOptionPane.showMessageDialog(null, "Invalid move. Cell already taken. Choose another cell.");
            }
        }

        private boolean checkWinner() {
            return checkRows() || checkColumns() || checkDiagonals();
        }

        private boolean checkRows() {
            for (int i = 0; i < 3; i++) {
                if (board[i][0] != '\0' && board[i][0] == board[i][1] && board[i][0] == board[i][2]) {
                    return true;
                }
            }
            return false;
        }

        private boolean checkColumns() {
            for (int i = 0; i < 3; i++) {
                if (board[0][i] != '\0' && board[0][i] == board[1][i] && board[0][i] == board[2][i]) {
                    return true;
                }
            }
            return false;
        }

        private boolean checkDiagonals() {
            return (board[0][0] != '\0' && board[0][0] == board[1][1] && board[0][0] == board[2][2]) ||
                   (board[0][2] != '\0' && board[0][2] == board[1][1] && board[0][2] == board[2][0]);
        }

        private boolean isBoardFull() {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == '\0') {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TicTacToe());
    }
}

/*
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
*/
  

        

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
//}
