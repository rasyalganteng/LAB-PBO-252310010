package com.ibik.pbo.Pembelajaran;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Latihan01 extends JFrame {

    private final JButton btnHalo = new JButton("ハロー");
    private final JButton btnEveryone = new JButton("ทุกคน");
    private final JButton btnIbik = new JButton("IBIK");

    public Latihan01() {
        super("Latihan 01");
        setLayout(new FlowLayout());

        add(btnHalo);
        add(btnEveryone);
        add(btnIbik);

        btnHalo.addActionListener(e -> tampilkanPesan(
                "You just click ハロー",
                "ハロー is a word for 'Hello'"));

        btnEveryone.addActionListener(e -> tampilkanPesan(
                "You just click ทุกคน",
                "ทุกคน is a word for 'Everyone'"));

        btnIbik.addActionListener(e -> tampilkanPesan(
                "You just click IBIK",
                "IBIK is an acronym for 'Institute Bisnis dan Informatika Kesatuan'"));

        setSize(300, 120);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void tampilkanPesan(String judul, String pesan) {
        JOptionPane.showMessageDialog(this, pesan, judul, JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Latihan01().setVisible(true));
    }
}
