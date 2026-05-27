package model.entities;

import model.enums.BloodType;

public class OrderItem {
    private BloodType bloodType;
    private int quantity;

    public OrderItem(BloodType bloodType, int quantity) {
        this.bloodType = bloodType;
        this.quantity = quantity;
    }

    public BloodType getBloodType() { return bloodType; }
    public int getQuantity() { return quantity; }
}