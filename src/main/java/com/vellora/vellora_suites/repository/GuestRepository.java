package com.vellora.vellora_suites.repository;

import com.vellora.vellora_suites.model.Guest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestRepository extends JpaRepository<Guest, Long> {
}
