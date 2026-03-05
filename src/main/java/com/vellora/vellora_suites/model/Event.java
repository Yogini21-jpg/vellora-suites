package com.vellora.vellora_suites.model;

import jakarta.persistence.*;

@Entity
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String guest;
    private String email;
    private String eventDate;
    private int guests;
    private String details;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getGuest() { return guest; }
    public void setGuest(String guest) { this.guest = guest; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getEventDate() { return eventDate; }
    public void setEventDate(String eventDate) { this.eventDate = eventDate; }
    public int getGuests() { return guests; }
    public void setGuests(int guests) { this.guests = guests; }
    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
}
