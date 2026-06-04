package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Specialty;
import com.tecsup.petclinic.entities.Vet;
import com.tecsup.petclinic.repositories.SpecialtyRepository;
import com.tecsup.petclinic.repositories.VetRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class VetSpecialtyServiceImpl implements VetSpecialtyService {

    private final VetRepository vetRepository;
    private final SpecialtyRepository specialtyRepository;

    @Override
    @Transactional
    public void assignSpecialty(Integer vetId, Integer specId) {

        Vet vet = vetRepository.findById(vetId)
                .orElseThrow(() -> new IllegalArgumentException("Vet not found: " + vetId));

        Specialty specialty = specialtyRepository.findById(specId)
                .orElseThrow(() -> new IllegalArgumentException("Specialty not found: " + specId));

        // Check for duplicate
        if (vet.getSpecialties() != null && vet.getSpecialties().contains(specialty)) {
            throw new IllegalStateException(
                    "Vet " + vetId + " already has specialty " + specId);
        }

        vet.getSpecialties().add(specialty);
        vetRepository.save(vet);
        log.info("Assigned specialty {} to vet {}", specId, vetId);
    }

    @Override
    @Transactional
    public void removeSpecialty(Integer vetId, Integer specId) {

        Vet vet = vetRepository.findById(vetId)
                .orElseThrow(() -> new IllegalArgumentException("Vet not found: " + vetId));

        Specialty specialty = specialtyRepository.findById(specId)
                .orElseThrow(() -> new IllegalArgumentException("Specialty not found: " + specId));

        vet.getSpecialties().remove(specialty);
        vetRepository.save(vet);
        log.info("Removed specialty {} from vet {}", specId, vetId);
    }
}
