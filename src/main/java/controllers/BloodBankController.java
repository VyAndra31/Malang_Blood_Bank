package controllers;

import model.entities.BloodBank;
import model.entities.BloodStock;
import model.enums.BloodType;
import services.BloodBankService;
import java.util.List;

public class BloodBankController {
    private BloodBankService bloodBankService;

    public BloodBankController(BloodBankService bloodBankService) {
        this.bloodBankService = bloodBankService;
    }

    public int getStock(BloodType bloodType) {
        return bloodBankService.getStock(bloodType);
    }

    public boolean isStockAvailable(BloodType bloodType, int quantity) {
        return bloodBankService.isStockAvailable(bloodType, quantity);
    }

    public List<BloodStock> getAllStocks() {
        return bloodBankService.getBloodBank().getBloodStocks();
    }

    public BloodBank getBloodBank() {
        return bloodBankService.getBloodBank();
    }
}