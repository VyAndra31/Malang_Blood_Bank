package views;

import controllers.HospitalController;
import controllers.OrderController;
import model.entities.Hospital;
import model.entities.Order;
import model.entities.OrderItem;
import model.enums.BloodType;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class OrderPanel extends JPanel {

    private OrderController orderController;
    private HospitalController hospitalController;
    private DefaultTableModel orderTableModel;
    private DefaultTableModel itemTableModel;
    private JComboBox<Hospital> hospitalCombo;
    private JComboBox<BloodType> bloodTypeCombo;
    private JTextField quantityField;

    public OrderPanel(OrderController orderController,
                      HospitalController hospitalController) {
        this.orderController  = orderController;
        this.hospitalController = hospitalController;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(createFormPanel(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
        loadData();
    }

    private JPanel createFormPanel() {
        JPanel wrapper = new JPanel(new BorderLayout(5, 5));

        JPanel topForm = new JPanel(new GridBagLayout());
        topForm.setBorder(BorderFactory.createTitledBorder("Buat Order Darah"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        hospitalCombo  = new JComboBox<>();
        hospitalController.getAllHospitals().forEach(h -> hospitalCombo.addItem(h));
        bloodTypeCombo = new JComboBox<>(BloodType.values());
        quantityField  = new JTextField(10);

        gbc.gridx = 0; gbc.gridy = 0; topForm.add(new JLabel("Rumah Sakit :"), gbc);
        gbc.gridx = 1; topForm.add(hospitalCombo, gbc);

        JButton refreshHospitalBtn = new JButton("Refresh Hospital");
        refreshHospitalBtn.setFont(new Font("Arial", Font.PLAIN, 11));
        refreshHospitalBtn.addActionListener(e -> {
            hospitalCombo.removeAllItems();
            hospitalController.getAllHospitals().forEach(h -> hospitalCombo.addItem(h));
        });
        gbc.gridx = 2; topForm.add(refreshHospitalBtn, gbc);

        gbc.gridx = 0; gbc.gridy = 1; topForm.add(new JLabel("Golongan Darah :"), gbc);
        gbc.gridx = 1; topForm.add(bloodTypeCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 2; topForm.add(new JLabel("Jumlah (kantong) :"), gbc);
        gbc.gridx = 1; topForm.add(quantityField, gbc);

        String[] itemCols = {"Golongan Darah", "Jumlah"};
        itemTableModel = new DefaultTableModel(itemCols, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        JTable itemTable = new JTable(itemTableModel);
        itemTable.setRowHeight(24);
        itemTable.setFont(new Font("Arial", Font.PLAIN, 12));
        itemTable.getTableHeader().setBackground(new Color(180, 0, 0));
        itemTable.getTableHeader().setForeground(Color.WHITE);
        JScrollPane itemScroll = new JScrollPane(itemTable);
        itemScroll.setPreferredSize(new Dimension(300, 100));

        JButton addItemBtn = new JButton("+ Tambah Item");
        addItemBtn.setBackground(new Color(0, 100, 180));
        addItemBtn.setForeground(Color.WHITE);
        addItemBtn.setFont(new Font("Arial", Font.BOLD, 11));
        addItemBtn.addActionListener(e -> {
            try {
                BloodType bt = (BloodType) bloodTypeCombo.getSelectedItem();
                int qty = Integer.parseInt(quantityField.getText());
                if (qty <= 0) throw new NumberFormatException();

                boolean merged = false;
                for (int i = 0; i < itemTableModel.getRowCount(); i++) {
                    BloodType existingBt = (BloodType) itemTableModel.getValueAt(i, 0);
                    if (existingBt == bt) {
                        int currentQty = (int) itemTableModel.getValueAt(i, 1);
                        itemTableModel.setValueAt(currentQty + qty, i, 1);
                        merged = true;
                        break;
                    }
                }

                if (!merged) {
                    itemTableModel.addRow(new Object[]{bt, qty});
                }

                quantityField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Jumlah harus angka positif!", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton removeItemBtn = new JButton("- Hapus Item");
        removeItemBtn.setFont(new Font("Arial", Font.BOLD, 11));
        removeItemBtn.addActionListener(e -> {
            int selected = itemTable.getSelectedRow();
            if (selected != -1) itemTableModel.removeRow(selected);
        });

        JButton submitBtn = new JButton("Buat Order");
        submitBtn.setBackground(new Color(180, 0, 0));
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setFont(new Font("Arial", Font.BOLD, 12));
        submitBtn.addActionListener(e -> addOrder());

        JPanel btnPanel = new JPanel();
        btnPanel.add(addItemBtn);
        btnPanel.add(removeItemBtn);
        btnPanel.add(submitBtn);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 3;
        topForm.add(itemScroll, gbc);

        gbc.gridy = 4;
        topForm.add(btnPanel, gbc);

        wrapper.add(topForm, BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Daftar Order"));
        String[] columns = {"ID Order", "Rumah Sakit", "Item Order", "Tanggal", "Status"};
        orderTableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        JTable table = new JTable(orderTableModel);
        table.setRowHeight(28);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(180, 0, 0));
        table.getTableHeader().setForeground(Color.WHITE);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private void addOrder() {
        Hospital hospital = (Hospital) hospitalCombo.getSelectedItem();
        if (hospital == null) {
            JOptionPane.showMessageDialog(this,
                    "Belum ada rumah sakit terdaftar!\nDaftarkan rumah sakit di tab Hospital dulu.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (itemTableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "Tambahkan minimal 1 item order!", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        List<OrderItem> items = new ArrayList<>();
        for (int i = 0; i < itemTableModel.getRowCount(); i++) {
            BloodType bt  = (BloodType) itemTableModel.getValueAt(i, 0);
            int qty       = (int) itemTableModel.getValueAt(i, 1);
            items.add(new OrderItem(bt, qty));
        }

        orderController.addOrder(hospital, items);
        itemTableModel.setRowCount(0);
        loadData();
        JOptionPane.showMessageDialog(this,
                "Order berhasil diproses!", "Sukses",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void loadData() {
        orderTableModel.setRowCount(0);
        List<Order> orders = orderController.getAllOrders();
        for (Order o : orders) {
            StringBuilder itemSummary = new StringBuilder();
            for (OrderItem item : o.getOrderItems()) {
                if (itemSummary.length() > 0) itemSummary.append(", ");
                itemSummary.append(item.getBloodType()).append(" x").append(item.getQuantity());
            }
            orderTableModel.addRow(new Object[]{
                    o.getId(),
                    o.getHospital().getName(),
                    itemSummary.toString(),
                    o.getOrderDate(),
                    o.getStatus()
            });
        }
    }
}