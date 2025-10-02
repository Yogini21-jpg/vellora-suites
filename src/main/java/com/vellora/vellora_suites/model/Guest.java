package com.vellora.vellora_suites.model;

import jakarta.persistence.*;

@Entity
public class Guest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // This fixes the NULL ID issue
    private Long id;

    private String fullname;
    private String phone;
    private String email;
    private String idproof;

    // Constructors
    public Guest() {}

    public Guest(String fullname, String phone, String email, String idproof) {
        this.fullname = fullname;
        this.phone = phone;
        this.email = email;
        this.idproof = idproof;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getIdproof() { return idproof; }
    public void setIdproof(String idproof) { this.idproof = idproof; }
}
