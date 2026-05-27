package services;

import model.entities.BloodBank;
import model.entities.BloodStock;
import model.enums.BloodType;

public class BloodBankService {
    private BloodBank bloodBank;

    public BloodBankService(BloodBank bloodBank) {
        this.bloodBank = bloodBank;
    }

    public void addStock(BloodType bloodType, int quantity) {
        for (BloodStock stock : bloodBank.getBloodStocks()) {
            if (stock.getBloodType() == bloodType) {
                stock.setQuantity(stock.getQuantity() + quantity);
                System.out.println("✓ Stok " + bloodType + " bertambah " + quantity
                        + " kantong, total: " + stock.getQuantity());
                return;
            }
        }
    }

    public void reduceStock(BloodType bloodType, int quantity) {
        for (BloodStock stock : bloodBank.getBloodStocks()) {
            if (stock.getBloodType() == bloodType) {
                stock.setQuantity(stock.getQuantity() - quantity);
                System.out.println("✓ Stok " + bloodType + " berkurang " + quantity
                        + " kantong, sisa: " + stock.getQuantity());
                return;
            }
        }
    }

    public int getStock(BloodType bloodType) {
        for (BloodStock stock : bloodBank.getBloodStocks()) {
            if (stock.getBloodType() == bloodType) return stock.getQuantity();
        }
        return 0;
    }

    public boolean isStockAvailable(BloodType bloodType, int quantity) {
        return getStock(bloodType) >= quantity;
    }

    public BloodBank getBloodBank() {
        return bloodBank;
    }
}