package model.entities;

import model.enums.BloodType;
import java.time.LocalDate;

public class Donor {
    private String id;
    private String name;
    private int age;
    private double weight;
    private BloodType bloodType;
    private LocalDate lastDonationDate;
    private String phone;

    public Donor(String id, String name, int age, double weight,
                 BloodType bloodType, LocalDate lastDonationDate, String phone) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.weight = weight;
        this.bloodType = bloodType;
        this.lastDonationDate = lastDonationDate;
        this.phone = phone;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getWeight() { return weight; }
    public BloodType getBloodType() { return bloodType; }
    public LocalDate getLastDonationDate() { return lastDonationDate; }
    public void setLastDonationDate(LocalDate lastDonationDate) {
        this.lastDonationDate = lastDonationDate;
    }
    public String getPhone() { return phone; }
}