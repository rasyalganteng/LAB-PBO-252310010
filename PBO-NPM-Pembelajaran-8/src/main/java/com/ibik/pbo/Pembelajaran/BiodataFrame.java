package com.ibik.pbo.Pembelajaran;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/** Soal 2: Form Registrasi / Biodata. */
public class BiodataFrame extends JFrame implements ActionListener {
    private final JTextField txtFullname = new JTextField(16);
    private final JTextField txtEmail = new JTextField(16);
    private final JTextField txtPhone = new JTextField(16);
    private final JRadioButton rbMale = new JRadioButton("Male", true);
    private final JRadioButton rbFemale = new JRadioButton("Female");
    private final JComboBox<String> cmbCitizenship =
            new JComboBox<>(new String[]{"Indonesia", "Malaysia", "Singapore", "Lainnya"});
    private final JButton btnSubmit = new JButton("Submit");

    public BiodataFrame() {
        super("Register");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 8, 5, 8);
        c.anchor = GridBagConstraints.WEST;

        ButtonGroup bg = new ButtonGroup();
        bg.add(rbMale);
        bg.add(rbFemale);
        JPanel panelGender = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        panelGender.add(rbMale);
        panelGender.add(rbFemale);

        addRow(c, 0, "Fullname", txtFullname);
        addRow(c, 1, "Email", txtEmail);
        addRow(c, 2, "Phone", txtPhone);
        addRow(c, 3, "Gender", panelGender);
        addRow(c, 4, "Citizenship", cmbCitizenship);

        c.gridx = 1; c.gridy = 5; c.anchor = GridBagConstraints.EAST;
        add(btnSubmit, c);
        c.gridx = 0; c.gridy = 6; c.gridwidth = 2; c.anchor = GridBagConstraints.CENTER;
        add(new JLabel("copyright IBIK @ 2022"), c);

        btnSubmit.addActionListener(this);
        pack();
        setLocationRelativeTo(null);
    }

    private void addRow(GridBagConstraints c, int row, String label, JComponent comp) {
        c.gridwidth = 1; c.anchor = GridBagConstraints.WEST;
        c.gridx = 0; c.gridy = row; add(new JLabel(label), c);
        c.gridx = 1; add(comp, c);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String gender = rbMale.isSelected() ? "Male" : "Female";
        String info = "Data anda adalah:\n"
                + "Fullname: " + txtFullname.getText() + "\n"
                + "Email: " + txtEmail.getText() + "\n"
                + "Phone: " + txtPhone.getText() + "\n"
                + "Gender: " + gender + "\n"
                + "Citizenship: " + cmbCitizenship.getSelectedItem();
        JOptionPane.showMessageDialog(this, info, "Berhasil ditambahkan",
                JOptionPane.INFORMATION_MESSAGE);
    }
}