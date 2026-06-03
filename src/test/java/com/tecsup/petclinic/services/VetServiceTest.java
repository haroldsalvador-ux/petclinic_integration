package com.tecsup.petclinic.services;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
public class VetServiceTest {

    @Autowired
    private VetService vetService;

    /**
     * Asigna la especialidad 2 (surgery) al vet 1 (James Carter, sin especialidades en seed)
     * y verifica que la fila aparece en vet_specialties.
     */
    @Test
    @Transactional
    public void testAssignSpecialtyToVet() {

        int VET_ID = 1;        // James Carter — sin especialidades en datos semilla
        int SPECIALTY_ID = 2;  // surgery

        assertFalse(vetService.hasSpecialty(VET_ID, SPECIALTY_ID),
                "El vet no debería tener la especialidad antes de asignarla");

        vetService.assignSpecialty(VET_ID, SPECIALTY_ID);

        assertTrue(vetService.hasSpecialty(VET_ID, SPECIALTY_ID),
                "La fila debe existir en vet_specialties tras la asignación");

        log.info("testAssignSpecialtyToVet OK — vet_id={} specialty_id={}", VET_ID, SPECIALTY_ID);
    }

    /**
     * Elimina la especialidad 1 (radiology) del vet 2 (Helen Leary, que la tiene en seed)
     * y verifica que la fila desaparece de vet_specialties.
     */
    @Test
    @Transactional
    public void testRemoveSpecialtyFromVet() {

        int VET_ID = 2;        // Helen Leary — tiene specialty_id=1 en datos semilla
        int SPECIALTY_ID = 1;  // radiology

        assertTrue(vetService.hasSpecialty(VET_ID, SPECIALTY_ID),
                "El vet debe tener la especialidad antes de quitarla");

        vetService.removeSpecialty(VET_ID, SPECIALTY_ID);

        assertFalse(vetService.hasSpecialty(VET_ID, SPECIALTY_ID),
                "La fila no debe existir en vet_specialties tras la eliminación");

        log.info("testRemoveSpecialtyFromVet OK — vet_id={} specialty_id={}", VET_ID, SPECIALTY_ID);
    }

    /**
     * Re-inserta la misma combinación (vet_id=2, specialty_id=1) que ya existe en seed.
     * La PK compuesta debe rechazar el duplicado con DataIntegrityViolationException.
     */
    @Test
    public void testAssignDuplicate_ShouldFail() {

        int VET_ID = 2;        // Helen Leary — ya tiene specialty_id=1
        int SPECIALTY_ID = 1;  // radiology

        assertThrows(DataIntegrityViolationException.class, () ->
                vetService.assignSpecialty(VET_ID, SPECIALTY_ID),
                "Re-asignar la misma especialidad debe fallar por PK compuesta duplicada"
        );

        log.info("testAssignDuplicate_ShouldFail OK — duplicado rechazado correctamente");
    }
}
