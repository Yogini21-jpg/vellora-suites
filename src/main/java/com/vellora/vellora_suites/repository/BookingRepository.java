package com.vellora.vellora_suites.repository;

import com.vellora.vellora_suites.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
