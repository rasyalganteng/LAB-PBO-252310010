package com.ibik.pbo.Pembelajaran;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.geom.Path2D;
import java.awt.image.BufferedImage;

/**
 * Soal 5: KeyListener.
 *  - a / panah kiri  : gambar ke kiri
 *  - d / panah kanan : gambar ke kanan
 *  - w / panah atas  : gambar ke atas
 *  - s / panah bawah : gambar ke bawah
 *  - jika gambar berada di ujung layar frame maka berganti objek gambar
 */
public class KeyListenerDemo extends JFrame implements KeyListener {
    private static final int STEP = 10;
    private static final int W = 400, H = 300, SIZE = 60;

    private final Icon[] objek = { buatIkan(Color.WHITE, Color.RED), buatIkan(Color.YELLOW, new Color(0, 160, 0)) };
    private int objekAktif = 0;
    private final JLabel lbl = new JLabel(objek[0]);

    public KeyListenerDemo() {
        super("Contoh Key Listener");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(W, H);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(null);
        panel.setBackground(Color.BLUE);
        lbl.setBounds((W - SIZE) / 2, (H - SIZE) / 2 - 20, SIZE, SIZE);
        panel.add(lbl);
        setContentPane(panel);

        addKeyListener(this);
        setFocusable(true);
    }

    /** Menggambar objek "ikan" sederhana sebagai pengganti file gambar. */
    private static Icon buatIkan(Color badan, Color sirip) {
        BufferedImage img = new BufferedImage(SIZE, SIZE, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(sirip);
        Path2D ekor = new Path2D.Double();
        ekor.moveTo(4, 14); ekor.lineTo(22, 30); ekor.lineTo(4, 46); ekor.closePath();
        g.fill(ekor);
        g.setColor(badan);
        g.fillOval(14, 14, 42, 32);
        g.setColor(Color.BLACK);
        g.fillOval(42, 24, 8, 8);
        g.dispose();
        return new ImageIcon(img);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int x = lbl.getX(), y = lbl.getY();
        int kode = e.getKeyCode();
        if (kode == KeyEvent.VK_A || kode == KeyEvent.VK_LEFT) x -= STEP;
        else if (kode == KeyEvent.VK_D || kode == KeyEvent.VK_RIGHT) x += STEP;
        else if (kode == KeyEvent.VK_W || kode == KeyEvent.VK_UP) y -= STEP;
        else if (kode == KeyEvent.VK_S || kode == KeyEvent.VK_DOWN) y += STEP;
        else return;
        int maxX = getContentPane().getWidth() - SIZE;
        int maxY = getContentPane().getHeight() - SIZE;

        boolean ujung = x <= 0 || y <= 0 || x >= maxX || y >= maxY;
        x = Math.max(0, Math.min(x, maxX));
        y = Math.max(0, Math.min(y, maxY));
        lbl.setLocation(x, y);

        if (ujung) {                                  // sentuh tepi -> ganti objek
            objekAktif = (objekAktif + 1) % objek.length;
            lbl.setIcon(objek[objekAktif]);
        }
    }

    @Override public void keyTyped(KeyEvent e) { }
    @Override public void keyReleased(KeyEvent e) { }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KeyListenerDemo().setVisible(true));
    }
}