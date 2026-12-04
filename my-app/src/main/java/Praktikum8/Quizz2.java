package Praktikum8;


import java.awt.EventQueue;
import java.awt.Font;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class Quizz2 extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    private final String[] PILIHAN = {"BATU", "GUNTING", "KERTAS"};
    private final Random random = new Random();

    private int skorPlayer = 0;
    private int skorComputer = 0;

    private JLabel lblSkor;
    private JLabel lblPilihanPlayer;
    private JLabel lblPilihanComputer;
    private JLabel lblHasil;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Quizz2 frame = new Quizz2();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public Quizz2() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 680, 500);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null); // absolute layout

        Font fontBold = new Font("SansSerif", Font.BOLD, 16);

        JLabel lblSkorJudul = new JLabel("SKOR", SwingConstants.CENTER);
        lblSkorJudul.setFont(fontBold);
        lblSkorJudul.setBounds(250, 20, 180, 25);
        contentPane.add(lblSkorJudul);

        lblSkor = new JLabel("0   -   0", SwingConstants.CENTER);
        lblSkor.setFont(fontBold);
        lblSkor.setBounds(250, 45, 180, 25);
        contentPane.add(lblSkor);

        JLabel lblPlayer = new JLabel("PLAYER");
        lblPlayer.setFont(fontBold);
        lblPlayer.setBounds(40, 90, 150, 25);
        contentPane.add(lblPlayer);

        JLabel lblComputer = new JLabel("COMPUTER", SwingConstants.RIGHT);
        lblComputer.setFont(fontBold);
        lblComputer.setBounds(480, 90, 150, 25);
        contentPane.add(lblComputer);

        JButton btnBatu = new JButton("BATU");
        btnBatu.setFont(fontBold);
        btnBatu.setBounds(40, 130, 130, 35);
        btnBatu.addActionListener(e -> mulaiRonde("BATU"));
        contentPane.add(btnBatu);

        JButton btnGunting = new JButton("GUNTING");
        btnGunting.setFont(fontBold);
        btnGunting.setBounds(40, 210, 130, 35);
        btnGunting.addActionListener(e -> mulaiRonde("GUNTING"));
        contentPane.add(btnGunting);

        JButton btnKertas = new JButton("KERTAS");
        btnKertas.setFont(fontBold);
        btnKertas.setBounds(40, 290, 130, 35);
        btnKertas.addActionListener(e -> mulaiRonde("KERTAS"));
        contentPane.add(btnKertas);
        lblPilihanPlayer = new JLabel("-", SwingConstants.CENTER);
        lblPilihanPlayer.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblPilihanPlayer.setBounds(200, 200, 120, 30);
        contentPane.add(lblPilihanPlayer);

        lblPilihanComputer = new JLabel("-", SwingConstants.CENTER);
        lblPilihanComputer.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblPilihanComputer.setBounds(400, 200, 120, 30);
        contentPane.add(lblPilihanComputer);

        lblHasil = new JLabel("Pilih salah satu!", SwingConstants.CENTER);
        lblHasil.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblHasil.setBounds(200, 270, 320, 30);
        contentPane.add(lblHasil);

        JButton btnReset = new JButton("RESET");
        btnReset.setBounds(295, 400, 100, 30);
        btnReset.addActionListener(e -> reset());
        contentPane.add(btnReset);
    }

    private void mulaiRonde(String pilihanPlayer) {
        String pilihanComputer = PILIHAN[random.nextInt(3)];

        lblPilihanPlayer.setText(pilihanPlayer);
        lblPilihanComputer.setText(pilihanComputer);

        if (pilihanPlayer.equals(pilihanComputer)) {
            lblHasil.setText("SERI!");
        } else if ((pilihanPlayer.equals("BATU") && pilihanComputer.equals("GUNTING"))
                || (pilihanPlayer.equals("GUNTING") && pilihanComputer.equals("KERTAS"))
                || (pilihanPlayer.equals("KERTAS") && pilihanComputer.equals("BATU"))) {
            skorPlayer++;
            lblHasil.setText("PLAYER MENANG!");
        } else {
            skorComputer++;
            lblHasil.setText("COMPUTER MENANG!");
        }

        lblSkor.setText(skorPlayer + "   -   " + skorComputer);
    }

    private void reset() {
        skorPlayer = 0;
        skorComputer = 0;
        lblSkor.setText("0   -   0");
        lblPilihanPlayer.setText("-");
        lblPilihanComputer.setText("-");
        lblHasil.setText("Pilih salah satu!");
    }
}