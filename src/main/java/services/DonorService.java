package services;

import model.entities.Donor;
import model.enums.BloodType;
import utilities.DateValidator;
import utilities.IdGenerator;
import utilities.InputValidator;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DonorService {
    private List<Donor> donors = new ArrayList<>();
    private BloodBankService bloodBankService;

    public DonorService(BloodBankService bloodBankService) {
        this.bloodBankService = bloodBankService;
    }

    public void addDonor(String name, int age, double weight,
                         BloodType bloodType, LocalDate lastDonationDate, String phone) {
        if (!InputValidator.isNotEmpty(name)) {
            System.out.println("✗ Nama tidak boleh kosong!");
            return;
        }
        if (!InputValidator.isValidPhone(phone)) {
            System.out.println("✗ Nomor telepon tidak valid!");
            return;
        }
        String id = IdGenerator.generateDonorId();
        Donor donor = new Donor(id, name, age, weight, bloodType, lastDonationDate, phone);
        donors.add(donor);
        System.out.println("✓ Donor " + name + " berhasil ditambahkan dengan ID " + id);
    }

    public boolean isEligible(Donor donor) {
        if (!InputValidator.isValidAge(donor.getAge())) {
            System.out.println("✗ Umur donor harus minimal 17 tahun!");
            return false;
        }
        if (!InputValidator.isValidWeight(donor.getWeight())) {
            System.out.println("✗ Berat badan donor harus minimal 45 kg!");
            return false;
        }
        if (!DateValidator.isThreeMonthsPassed(donor.getLastDonationDate())) {
            System.out.println("✗ Donor harus menunggu minimal 3 bulan sejak donor terakhir!");
            return false;
        }
        return true;
    }

    public void donate(Donor donor) {
        bloodBankService.addStock(donor.getBloodType(), 1);
        donor.setLastDonationDate(LocalDate.now());
        System.out.println("✓ Donor " + donor.getName() + " berhasil melakukan donor darah!");
    }

    public Donor findDonorById(String id) {
        for (Donor d : donors) {
            if (d.getId().equals(id)) return d;
        }
        return null;
    }

    public List<Donor> getAllDonors() {
        return donors;
    }
}