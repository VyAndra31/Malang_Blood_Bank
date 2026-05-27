package model.entities;

import java.util.ArrayList;
import java.util.List;
import model.enums.BloodType;

public class BloodBank {
    private String id;
    private String name;
    private List<BloodStock> bloodStocks;

    public BloodBank(String id, String name) {
        this.id = id;
        this.name = name;
        this.bloodStocks = new ArrayList<>();
        for (BloodType type : BloodType.values()) {
            bloodStocks.add(new BloodStock(type, 0));
        }
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<BloodStock> getBloodStocks() { return bloodStocks; }
}