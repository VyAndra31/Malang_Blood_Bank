package model.entities;

import model.enums.BloodType;

public class BloodStock {
    private BloodType bloodType;
    private int quantity;

    public BloodStock(BloodType bloodType, int quantity) {
        this.bloodType = bloodType;
        this.quantity = quantity;
    }

    public BloodType getBloodType() { return bloodType; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}