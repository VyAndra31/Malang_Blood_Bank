package views;

import controllers.BloodBankController;
import model.entities.BloodStock;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BloodStockPanel extends JPanel {

    private BloodBankController bloodBankController;
    private DefaultTableModel tableModel;

    public BloodStockPanel(BloodBankController bloodBankController) {
        this.bloodBankController = bloodBankController;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel title = new JLabel("Stok Darah Tersedia");
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setForeground(new Color(180, 0, 0));

        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.setBackground(new Color(180, 0, 0));
        refreshBtn.setForeground(Color.WHITE);
        refreshBtn.setFont(new Font("Arial", Font.BOLD, 12));
        refreshBtn.addActionListener(e -> loadData());

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(title, BorderLayout.WEST);
        topPanel.add(refreshBtn, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);

        loadData();
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] columns = {"Golongan Darah", "Stok (Kantong)", "Status"};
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

    private void loadData() {
        tableModel.setRowCount(0);
        List<BloodStock> stocks = bloodBankController.getAllStocks();
        for (BloodStock stock : stocks) {
            String status = stock.getQuantity() == 0 ? "Habis" :
                    stock.getQuantity() < 5   ? "Menipis" : "Tersedia";
            tableModel.addRow(new Object[]{
                    stock.getBloodType(),
                    stock.getQuantity(),
                    status
            });
        }
    }
}