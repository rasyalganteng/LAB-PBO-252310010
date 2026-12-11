package com.ibik.pbo.Pembelajaran;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/** Soal 2: Form Penilaian Matakuliah PBO (tujuan akhir setelah Login). */
public class FormPenilaian extends JFrame implements ActionListener {
    private final JTextField txtNpm = new JTextField(20);
    private final JTextField txtNama = new JTextField(20);
    private final JRadioButton[] rbNilai = new JRadioButton[6];
    private final ButtonGroup groupNilai = new ButtonGroup();
    private final JButton btnSave = new JButton("Save");
    private final JButton btnDelete = new JButton("Delete");
    private final JButton btnClear = new JButton("Clear");
    private final JMenuItem miNew = new JMenuItem("New");
    private final JMenuItem miSave = new JMenuItem("Save");
    private final JMenuItem miExit = new JMenuItem("Exit");
    private final DefaultTableModel model =
            new DefaultTableModel(new String[]{"NPM", "Nama", "Nilai"}, 0);
    private final JTable table = new JTable(model);

    public FormPenilaian() {
        super("Latihan 05");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(640, 420);
        setLocationRelativeTo(null);

        // Menu: File (New, Save, Exit) | Edit | Help
        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("File");
        file.add(miNew); file.add(miSave); file.addSeparator(); file.add(miExit);
        bar.add(file);
        bar.add(new JMenu("Edit"));
        bar.add(new JMenu("Help"));
        setJMenuBar(bar);

        JLabel title = new JLabel("FORM PENILAIAN MATAKULIAH PBO", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 18f));
        add(title, BorderLayout.NORTH);

        // Panel input (kiri)
        JPanel form = new JPanel(new GridLayout(0, 1, 4, 4));
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        form.add(new JLabel("NPM"));
        form.add(txtNpm);
        form.add(new JLabel("Nama"));
        form.add(txtNama);
        form.add(new JLabel("Nilai"));
        JPanel panelNilai = new JPanel(new FlowLayout(FlowLayout.LEFT));
        String[] huruf = {"A", "B", "C", "D", "E", "F"};
        for (int i = 0; i < huruf.length; i++) {
            rbNilai[i] = new JRadioButton(huruf[i]);
            groupNilai.add(rbNilai[i]);
            panelNilai.add(rbNilai[i]);
        }
        form.add(panelNilai);
        JPanel panelBtn = new JPanel(new FlowLayout());
        panelBtn.add(btnSave); panelBtn.add(btnDelete); panelBtn.add(btnClear);
        form.add(panelBtn);
        add(form, BorderLayout.WEST);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Data awal seperti pada gambar
        model.addRow(new Object[]{"212318018", "FATHURAHMAN AL FARIZZI", "B"});
        model.addRow(new Object[]{"212318019", "MUHAMMAD RAFI ZUHAIR ARTA", "C"});
        model.addRow(new Object[]{"212318020", "MUHAMAD SUBHAN RIZKI AFIA", "A"});

        // Semua komponen memakai ActionListener
        btnSave.addActionListener(this);
        btnDelete.addActionListener(this);
        btnClear.addActionListener(this);
        miNew.addActionListener(this);
        miSave.addActionListener(this);
        miExit.addActionListener(this);
    }

    private String nilaiTerpilih() {
        for (JRadioButton rb : rbNilai) if (rb.isSelected()) return rb.getText();
        return null;
    }

    private void bersihkan() {
        txtNpm.setText("");
        txtNama.setText("");
        groupNilai.clearSelection();
    }

    private void simpan() {
        String nilai = nilaiTerpilih();
        if (txtNpm.getText().trim().isEmpty() || txtNama.getText().trim().isEmpty() || nilai == null) {
            JOptionPane.showMessageDialog(this, "NPM, Nama, dan Nilai wajib diisi!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        model.addRow(new Object[]{txtNpm.getText().trim(), txtNama.getText().trim(), nilai});
        bersihkan();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == btnSave || src == miSave) {
            simpan();
        } else if (src == btnClear || src == miNew) {
            bersihkan();
        } else if (src == btnDelete) {
            int row = table.getSelectedRow();
            if (row >= 0) model.removeRow(row);
            else JOptionPane.showMessageDialog(this, "Pilih baris yang akan dihapus.");
        } else if (src == miExit) {
            System.exit(0);
        }
    }
}