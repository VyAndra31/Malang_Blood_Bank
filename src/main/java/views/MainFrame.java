package views;

import controllers.BloodBankController;
import controllers.DonorController;
import controllers.HospitalController;
import controllers.OrderController;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private DonorController donorController;
    private HospitalController hospitalController;
    private BloodBankController bloodBankController;
    private OrderController orderController;

    public MainFrame(DonorController donorController,
                     HospitalController hospitalController,
                     BloodBankController bloodBankController,
                     OrderController orderController) {
        this.donorController = donorController;
        this.hospitalController = hospitalController;
        this.bloodBankController = bloodBankController;
        this.orderController = orderController;
        initComponents();
    }

    public void initComponents() {
        setTitle("Malang Blood Bank");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel header = new JPanel();
        header.setBackground(new Color(180, 0, 0));
        header.setPreferredSize(new Dimension(1000, 65));
        header.setLayout(new GridBagLayout());
        JLabel title = new JLabel("Malang Blood Bank Management System");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        header.add(title);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.PLAIN, 13));
        tabbedPane.addTab("Blood Stock", new BloodStockPanel(bloodBankController));
        tabbedPane.addTab("Donor", new DonorPanel(donorController));
        tabbedPane.addTab("Hospital", new HospitalPanel(hospitalController));
        tabbedPane.addTab("Order", new OrderPanel(orderController, hospitalController));

        add(header, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);
    }
}