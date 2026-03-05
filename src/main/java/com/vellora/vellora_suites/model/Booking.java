package com.vellora.vellora_suites.model;

import jakarta.persistence.*;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String guest;
    private String roomtype;
    private String checkin;
    private String checkout;

    public Booking() {}

    public Booking(String guest, String roomtype, String checkin, String checkout) {
        this.guest = guest;
        this.roomtype = roomtype;
        this.checkin = checkin;
        this.checkout = checkout;
    }

    public Long getId() { return id; }
    public String getGuest() { return guest; }
    public void setGuest(String guest) { this.guest = guest; }
    public String getRoomtype() { return roomtype; }
    public void setRoomtype(String roomtype) { this.roomtype = roomtype; }
    public String getCheckin() { return checkin; }
    public void setCheckin(String checkin) { this.checkin = checkin; }
    public String getCheckout() { return checkout; }
    public void setCheckout(String checkout) { this.checkout = checkout; }
}
