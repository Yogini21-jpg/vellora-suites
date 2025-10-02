package com.vellora.vellora_suites.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vellora.vellora_suites.model.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}

