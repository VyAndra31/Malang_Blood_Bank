package services;

import model.entities.Hospital;
import utilities.IdGenerator;
import java.util.ArrayList;
import java.util.List;

public class HospitalService {
    private List<Hospital> hospitals = new ArrayList<>();

    public void addHospital(String name, String phone) {
        String id = IdGenerator.generateHospitalId();
        Hospital hospital = new Hospital(id, name, phone);
        hospitals.add(hospital);
        System.out.println("✓ Hospital " + name + " berhasil ditambahkan dengan ID " + id);
    }

    public Hospital findHospitalById(String id) {
        for (Hospital h : hospitals) {
            if (h.getId().equals(id)) return h;
        }
        return null;
    }

    public List<Hospital> getAllHospitals() {
        return hospitals;
    }
}