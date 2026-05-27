package views;

import controllers.HospitalController;
import model.entities.Hospital;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class HospitalPanel extends JPanel {

    private HospitalController hospitalController;
    private DefaultTableModel tableModel;
    private JTextField nameField;
    private JTextField phoneField;

    public HospitalPanel(HospitalController hospitalController) {
        this.hospitalController = hospitalController;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(createFormPanel(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
        loadData();
    }

    private JPanel createFormPanel() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Tambah Rumah Sakit"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        nameField  = new JTextField(15);
        phoneField = new JTextField(15);

        gbc.gridx = 0; gbc.gridy = 0; form.add(new JLabel("Nama RS :"), gbc);
        gbc.gridx = 1; form.add(nameField, gbc);
        gbc.gridx = 2; form.add(new JLabel("No. Telepon :"), gbc);
        gbc.gridx = 3; form.add(phoneField, gbc);

        JButton addBtn = new JButton("Tambah Rumah Sakit");
        addBtn.setBackground(new Color(180, 0, 0));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFont(new Font("Arial", Font.BOLD, 12));
        addBtn.addActionListener(e -> addHospital());

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 4;
        form.add(addBtn, gbc);

        return form;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Daftar Rumah Sakit"));
        String[] columns = {"ID", "Nama", "No. Telepon"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        JTable table = new JTable(tableModel);
        table.setRowHeight(28);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(180, 0, 0));
        table.getTableHeader().setForeground(Color.WHITE);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private void addHospital() {
        String name  = nameField.getText();
        String phone = phoneField.getText();
        if (name.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Semua field harus diisi!", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        hospitalController.addHospital(name, phone);
        loadData();
        nameField.setText("");
        phoneField.setText("");
        JOptionPane.showMessageDialog(this,
                "Rumah sakit berhasil ditambahkan!", "Sukses",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<Hospital> hospitals = hospitalController.getAllHospitals();
        for (Hospital h : hospitals) {
            tableModel.addRow(new Object[]{h.getId(), h.getName(), h.getPhone()});
        }
    }
}