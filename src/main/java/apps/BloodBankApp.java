package apps;

import controllers.BloodBankController;
import controllers.DonorController;
import controllers.HospitalController;
import controllers.OrderController;
import model.entities.BloodBank;
import services.BloodBankService;
import services.DonorService;
import services.HospitalService;
import services.OrderService;
import views.MainFrame;
import javax.swing.SwingUtilities;

public class BloodBankApp {

    public static void main(String[] args) {

        BloodBank bloodBank = new BloodBank("BB001", "Malang Blood Bank");
        BloodBankService bloodBankService = new BloodBankService(bloodBank);
        DonorService donorService = new DonorService(bloodBankService);
        HospitalService hospitalService = new HospitalService();
        OrderService orderService = new OrderService(bloodBankService);
        DonorController donorController = new DonorController(donorService);
        HospitalController hospitalController = new HospitalController(hospitalService);
        BloodBankController bloodBankController = new BloodBankController(bloodBankService);
        OrderController orderController = new OrderController(orderService);

        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame(
                    donorController,
                    hospitalController,
                    bloodBankController,
                    orderController
            );
            mainFrame.setVisible(true);
        });
    }
}