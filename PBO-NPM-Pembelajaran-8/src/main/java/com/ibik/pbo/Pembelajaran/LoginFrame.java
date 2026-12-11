package com.ibik.pbo.Pembelajaran;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/** Soal 2: Form Login. Titik awal alur aplikasi. */
public class LoginFrame extends JFrame implements ActionListener {
    private final JTextField txtEmail = new JTextField(18);
    private final JPasswordField txtPassword = new JPasswordField(18);
    private final JCheckBox chkRemember = new JCheckBox("Remember password ?");
    private final JButton btnRegistrasi = new JButton("Registrasi");
    private final JButton btnLogin = new JButton("Login");

    public LoginFrame() {
        super("Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 8, 6, 8);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0; c.gridy = 0; add(new JLabel("Email"), c);
        c.gridx = 1; add(txtEmail, c);
        c.gridx = 0; c.gridy = 1; add(new JLabel("Password"), c);
        c.gridx = 1; add(txtPassword, c);
        c.gridx = 1; c.gridy = 2; add(chkRemember, c);

        JPanel panelBtn = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        panelBtn.add(btnRegistrasi);
        panelBtn.add(btnLogin);
        c.gridx = 0; c.gridy = 3; c.gridwidth = 2; c.anchor = GridBagConstraints.CENTER;
        add(panelBtn, c);

        c.gridy = 4;
        add(new JLabel("copyright IBIK @ 2022"), c);

        btnRegistrasi.addActionListener(this);
        btnLogin.addActionListener(this);

        pack();
        setLocationRelativeTo(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnLogin) {
            JOptionPane.showMessageDialog(this,
                    "Selamat datang Asisten Dosen PBO",
                    "Data Informasi", JOptionPane.INFORMATION_MESSAGE);
            new FormPenilaian().setVisible(true);   // alur: Login -> Form Penilaian
            dispose();
        } else if (e.getSource() == btnRegistrasi) {
            new BiodataFrame().setVisible(true);    // alur: Registrasi -> Biodata
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}