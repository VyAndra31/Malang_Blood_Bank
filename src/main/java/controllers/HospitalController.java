package controllers;

import model.entities.Hospital;
import services.HospitalService;
import java.util.List;

public class HospitalController {
    private HospitalService hospitalService;

    public HospitalController(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    public void addHospital(String name, String phone) {
        hospitalService.addHospital(name, phone);
    }

    public Hospital findHospitalById(String id) {
        return hospitalService.findHospitalById(id);
    }

    public List<Hospital> getAllHospitals() {
        return hospitalService.getAllHospitals();
    }
}