package model;

import java.time.LocalDateTime;

public class Customer {
    private int id;
    private String name;
    private String email;
    private String phone;
    private String status; // Active / Inactive / Lead
    private LocalDateTime lastContact;

    public Customer(int id, String name, String email, String phone, String status) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.status = status;
        this.lastContact = LocalDateTime.now();
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getLastContact() {
        return lastContact;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void updateLastContact() {
        this.lastContact = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return String.format("[%d] %s | %s | %s | %s | Last Contact: %s",
                id, name, email, phone, status, lastContact);
    }
}
