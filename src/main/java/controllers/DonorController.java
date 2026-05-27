package controllers;

import model.entities.Donor;
import model.enums.BloodType;
import services.DonorService;
import java.time.LocalDate;
import java.util.List;

public class DonorController {
    private DonorService donorService;

    public DonorController(DonorService donorService) {
        this.donorService = donorService;
    }

    public void addDonor(String name, int age, double weight,
                         BloodType bloodType, LocalDate lastDonationDate, String phone) {
        donorService.addDonor(name, age, weight, bloodType, lastDonationDate, phone);
    }

    public void donate(String donorId) {
        Donor donor = donorService.findDonorById(donorId);
        if (donor == null) {
            System.out.println("✗ Donor tidak ditemukan!");
            return;
        }
        if (!donorService.isEligible(donor)) return;
        donorService.donate(donor);
    }

    public boolean isEligible(Donor donor) {
        return donorService.isEligible(donor);
    }

    public Donor findDonorById(String id) {
        return donorService.findDonorById(id);
    }

    public List<Donor> getAllDonors() {
        return donorService.getAllDonors();
    }
}