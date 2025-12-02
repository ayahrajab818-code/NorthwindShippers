package com.pluralsight.Model;

public class Shipper {

    private int shipperId;
    private String name;
    private String phone;

    public Shipper(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
    // Constructor for reading from database (with ID)
    public Shipper(int id, String name, String phone) {
        this.shipperId = id;
        this.name = name;
        this.phone = phone;
    }


    public int getShipperId() {
        return shipperId;
    }

    public void setShipperId(int shipperId) {
        this.shipperId = shipperId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return shipperId + " | " + name + " | " + phone;
    }
}
