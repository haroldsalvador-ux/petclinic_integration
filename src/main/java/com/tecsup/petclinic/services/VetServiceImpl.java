package com.tecsup.petclinic.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class VetServiceImpl implements VetService {

    private final JdbcTemplate jdbc;

    public VetServiceImpl(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public void assignSpecialty(Integer vetId, Integer specialtyId) {
        jdbc.update(
            "INSERT INTO vet_specialties (vet_id, specialty_id) VALUES (?, ?)",
            vetId, specialtyId
        );
        log.info("Assigned specialty {} to vet {}", specialtyId, vetId);
    }

    @Override
    public void removeSpecialty(Integer vetId, Integer specialtyId) {
        jdbc.update(
            "DELETE FROM vet_specialties WHERE vet_id = ? AND specialty_id = ?",
            vetId, specialtyId
        );
        log.info("Removed specialty {} from vet {}", specialtyId, vetId);
    }

    @Override
    public boolean hasSpecialty(Integer vetId, Integer specialtyId) {
        Integer count = jdbc.queryForObject(
            "SELECT COUNT(*) FROM vet_specialties WHERE vet_id = ? AND specialty_id = ?",
            Integer.class, vetId, specialtyId
        );
        return count != null && count > 0;
    }
}
