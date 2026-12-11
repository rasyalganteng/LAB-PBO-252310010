package com.ibik.pbo.Pembelajaran;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

/** Soal 4: Tic Tac Toe memakai MouseListener. Pemain X dan O bergantian. */
public class TicTacToe extends JFrame implements MouseListener {
    private final JLabel lblScore = new JLabel("Score X | O  0", SwingConstants.CENTER);
    private final JLabel[][] cell = new JLabel[3][3];
    private boolean giliranX = true;
    private int skorX = 0, skorO = 0;

    public TicTacToe() {
        super("Tic Tac Toe");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(360, 380);
        setLocationRelativeTo(null);
        updateScore();
        add(lblScore, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(3, 3, 2, 2));
        grid.setBackground(Color.GRAY);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                JLabel l = new JLabel("", SwingConstants.CENTER);
                l.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 40));
                l.setOpaque(true);
                l.setBackground(Color.WHITE);
                l.addMouseListener(this);
                cell[r][c] = l;
                grid.add(l);
            }
        }
        add(grid, BorderLayout.CENTER);
    }

    private void updateScore() {
        lblScore.setText("Score X | O : " + skorX + " | " + skorO);
    }

    private String pemenang() {
        for (int i = 0; i < 3; i++) {
            if (sama(cell[i][0], cell[i][1], cell[i][2])) return cell[i][0].getText();
            if (sama(cell[0][i], cell[1][i], cell[2][i])) return cell[0][i].getText();
        }
        if (sama(cell[0][0], cell[1][1], cell[2][2])) return cell[0][0].getText();
        if (sama(cell[0][2], cell[1][1], cell[2][0])) return cell[0][2].getText();
        return null;
    }

    private boolean sama(JLabel a, JLabel b, JLabel c) {
        return !a.getText().isEmpty() && a.getText().equals(b.getText()) && a.getText().equals(c.getText());
    }

    private boolean penuh() {
        for (JLabel[] row : cell) for (JLabel l : row) if (l.getText().isEmpty()) return false;
        return true;
    }

    private void reset() {
        for (JLabel[] row : cell) for (JLabel l : row) l.setText("");
        giliranX = true;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        JLabel l = (JLabel) e.getSource();
        if (!l.getText().isEmpty()) return;          // kotak sudah terisi
        l.setText(giliranX ? "X" : "O");
        l.setForeground(giliranX ? Color.BLUE : Color.RED);

        String menang = pemenang();
        if (menang != null) {
            if (menang.equals("X")) skorX++; else skorO++;
            updateScore();
            JOptionPane.showMessageDialog(this, menang + " got point 1", "Message",
                    JOptionPane.INFORMATION_MESSAGE);
            reset();
        } else if (penuh()) {
            JOptionPane.showMessageDialog(this, "Seri!", "Message", JOptionPane.INFORMATION_MESSAGE);
            reset();
        } else {
            giliranX = !giliranX;
        }
    }

    @Override public void mousePressed(MouseEvent e) { }
    @Override public void mouseReleased(MouseEvent e) { }
    @Override public void mouseEntered(MouseEvent e) { ((JLabel) e.getSource()).setBackground(new Color(230, 240, 255)); }
    @Override public void mouseExited(MouseEvent e) { ((JLabel) e.getSource()).setBackground(Color.WHITE); }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TicTacToe().setVisible(true));
    }
}