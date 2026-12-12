package ru.tictactoe;

import javax.swing.*;
import java.awt.*;

public class GameWindow extends JFrame {
    private TicTacToe ticTacToe;

    private JButton newGame;
    private JLabel infoLabel;
    private JButton[][] buttons = new JButton[3][3];

    public GameWindow(TicTacToe ticTacToe) {
        this.ticTacToe = ticTacToe;

        setTitle("Крестики нолики");
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel buttonPanel = new JPanel(new FlowLayout());
        newGame = new JButton("Новая игра");
        add(buttonPanel, BorderLayout.SOUTH);

        infoLabel = new JLabel("Информация о игре", SwingConstants.CENTER);
        infoLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(infoLabel, BorderLayout.NORTH);

        buttonPanel.add(newGame);

        JPanel field = new JPanel(new GridLayout(3, 3));
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                final int r = row;
                final int c = col;
                JButton cell = new JButton();
                cell.setFont(new Font("Arial", Font.BOLD, 40));
                cell.addActionListener(e -> handleCellClick(r, c));
                buttons[row][col] = cell;
                field.add(cell);
            }
        }
        add(field, BorderLayout.CENTER);

        newGame.addActionListener(e -> {
            ticTacToe.newGame();
            infoLabel.setText("Ход игрока: " + ticTacToe.getPlayer());
            updateField();
            for (JButton[] r : buttons) {
                for (JButton b : r) {
                    b.setEnabled(true);
                }
            }
        });

        updateField();
        setVisible(true);
    }

    private void updateField() {
        String[][] current = ticTacToe.getField();
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                String cell = current[row][col];
                buttons[row][col].setText(cell.equals("-") ? "" : cell);
            }
        }
    }

    private void handleCellClick(int row, int col) {
        String result = ticTacToe.makeMove(row + 1, col + 1);
        updateField();

        if (ticTacToe.checkGame() != null) {
            for (JButton[] r : buttons) {
                for (JButton b : r) {
                    b.setEnabled(false);
                }
            }
            infoLabel.setText(result);
        } else {
            infoLabel.setText("Ход игрока: " + ticTacToe.getPlayer());
        }
    }
}
