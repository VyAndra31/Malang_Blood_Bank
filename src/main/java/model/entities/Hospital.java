package model.entities;

public class Hospital {
    private String id;
    private String name;
    private String phone;

    public Hospital(String id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    @Override
    public String toString() { return name; }
}