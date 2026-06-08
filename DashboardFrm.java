package com.smartcrm;

public class Client {
    private int id;
    private String clientName;
    private String company;
    private String phone;
    private String email;
    private String address;
    private String status;
    private String source;
    private String notes;

    public Client() {
    }

    public Client(String clientName, String company, String phone, String email,
                  String address, String status, String source, String notes) {
        this.clientName = clientName;
        this.company = company;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.status = status;
        this.source = source;
        this.notes = notes;
    }

    public Client(int id, String clientName, String company, String phone, String email,
                  String address, String status, String source, String notes) {
        this.id = id;
        this.clientName = clientName;
        this.company = company;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.status = status;
        this.source = source;
        this.notes = notes;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}