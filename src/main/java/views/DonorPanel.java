package views;

import controllers.DonorController;
import model.entities.Donor;
import model.enums.BloodType;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class DonorPanel extends JPanel {

    private DonorController donorController;
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField nameField;
    private JTextField ageField;
    private JTextField weightField;
    private JTextField phoneField;
    private JComboBox<BloodType> bloodTypeCombo;
    private JCheckBox neverDonatedCheck;

    public DonorPanel(DonorController donorController) {
        this.donorController = donorController;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(createFormPanel(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
        loadData();
    }

    private JPanel createFormPanel() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Tambah Donor Baru"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        nameField         = new JTextField(15);
        ageField          = new JTextField(15);
        weightField       = new JTextField(15);
        phoneField        = new JTextField(15);
        bloodTypeCombo    = new JComboBox<>(BloodType.values());
        neverDonatedCheck = new JCheckBox("Belum pernah donor");

        gbc.gridx = 0; gbc.gridy = 0; form.add(new JLabel("Nama :"), gbc);
        gbc.gridx = 1; form.add(nameField, gbc);
        gbc.gridx = 2; form.add(new JLabel("Umur :"), gbc);
        gbc.gridx = 3; form.add(ageField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; form.add(new JLabel("Berat (kg) :"), gbc);
        gbc.gridx = 1; form.add(weightField, gbc);
        gbc.gridx = 2; form.add(new JLabel("No. Telepon :"), gbc);
        gbc.gridx = 3; form.add(phoneField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; form.add(new JLabel("Golongan Darah :"), gbc);
        gbc.gridx = 1; form.add(bloodTypeCombo, gbc);
        gbc.gridx = 2; form.add(neverDonatedCheck, gbc);

        JButton addBtn = new JButton("Tambah Donor");
        addBtn.setBackground(new Color(180, 0, 0));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFont(new Font("Arial", Font.BOLD, 12));
        addBtn.addActionListener(e -> addDonor());

        JButton donateBtn = new JButton("Proses Donor");
        donateBtn.setBackground(new Color(73, 0, 0));
        donateBtn.setForeground(Color.WHITE);
        donateBtn.setFont(new Font("Arial", Font.BOLD, 12));
        donateBtn.addActionListener(e -> processDonate());

        JPanel btnPanel = new JPanel();
        btnPanel.add(addBtn);
        btnPanel.add(donateBtn);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 4;
        form.add(btnPanel, gbc);

        return form;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Daftar Donor"));
        String[] columns = {"ID", "Nama", "Umur", "Berat", "Gol. Darah", "No. Telepon", "Donor Terakhir"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(28);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(180, 0, 0));
        table.getTableHeader().setForeground(Color.WHITE);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private void addDonor() {
        try {
            String name     = nameField.getText();
            int age         = Integer.parseInt(ageField.getText());
            double weight   = Double.parseDouble(weightField.getText());
            String phone    = phoneField.getText();
            BloodType bloodType = (BloodType) bloodTypeCombo.getSelectedItem();
            LocalDate lastDonation = neverDonatedCheck.isSelected()
                    ? null : LocalDate.now().minusMonths(4);

            donorController.addDonor(name, age, weight, bloodType, lastDonation, phone);
            loadData();
            clearForm();
            JOptionPane.showMessageDialog(this,
                    "Donor berhasil ditambahkan!", "Sukses",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Umur dan berat harus berupa angka!", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void processDonate() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Pilih donor dari tabel dulu!", "Peringatan",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String donorId = (String) tableModel.getValueAt(selectedRow, 0);
        Donor donor = donorController.findDonorById(donorId);

        if (donor == null) {
            JOptionPane.showMessageDialog(this,
                    "Donor tidak ditemukan!", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!donorController.isEligible(donor)) {
            JOptionPane.showMessageDialog(this,
                    "Donor tidak eligible!\nCek umur, berat badan, dan jarak donor terakhir.",
                    "Tidak Eligible", JOptionPane.WARNING_MESSAGE);
            return;
        }

        donorController.donate(donorId);
        loadData();
        JOptionPane.showMessageDialog(this,
                "Donor berhasil diproses! Stok darah bertambah.",
                "Sukses", JOptionPane.INFORMATION_MESSAGE);
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<Donor> donors = donorController.getAllDonors();
        for (Donor d : donors) {
            tableModel.addRow(new Object[]{
                    d.getId(),
                    d.getName(),
                    d.getAge(),
                    d.getWeight(),
                    d.getBloodType(),
                    d.getPhone(),
                    d.getLastDonationDate() == null ? "Belum pernah" : d.getLastDonationDate()
            });
        }
    }

    private void clearForm() {
        nameField.setText("");
        ageField.setText("");
        weightField.setText("");
        phoneField.setText("");
        neverDonatedCheck.setSelected(false);
    }
}