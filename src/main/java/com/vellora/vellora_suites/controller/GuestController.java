package com.vellora.vellora_suites.controller;

import com.vellora.vellora_suites.model.Guest;
import com.vellora.vellora_suites.repository.GuestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guests")
@CrossOrigin // Allows frontend JS to call backend
public class GuestController {

    @Autowired
    private GuestRepository guestRepository;

    @PostMapping
    public Guest createGuest(@RequestBody Guest guest) {
        return guestRepository.save(guest);
    }

    @GetMapping
    public List<Guest> getAllGuests() {
        return guestRepository.findAll();
    }
}
