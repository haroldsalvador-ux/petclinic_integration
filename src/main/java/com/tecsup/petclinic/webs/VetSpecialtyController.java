package com.tecsup.petclinic.webs;

import com.tecsup.petclinic.services.VetSpecialtyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * REST controller for managing vet-specialty assignments.
 *
 * POST   /vet-specialties          → 201 Created   (assign specialty to vet)
 * DELETE /vet-specialties/{vetId}/{specId} → 200 OK (remove specialty from vet)
 */
@RestController
@RequestMapping("/vet-specialties")
@RequiredArgsConstructor
@Slf4j
public class VetSpecialtyController {

    private final VetSpecialtyService vetSpecialtyService;

    /**
     * Assign a specialty to a vet.
     * Request body: { "vetId": 1, "specId": 2 }
     */
    @PostMapping
    public ResponseEntity<?> assignSpecialty(@RequestBody Map<String, Integer> body) {

        Integer vetId  = body.get("vetId");
        Integer specId = body.get("specId");

        if (vetId == null || specId == null) {
            return ResponseEntity.badRequest()
                    .body("Body must contain 'vetId' and 'specId'");
        }

        try {
            vetSpecialtyService.assignSpecialty(vetId, specId);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Specialty " + specId + " assigned to vet " + vetId);

        } catch (IllegalArgumentException e) {
            // vet or specialty not found
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());

        } catch (IllegalStateException e) {
            // duplicate assignment
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    /**
     * Remove a specialty from a vet.
     */
    @DeleteMapping("/{vetId}/{specId}")
    public ResponseEntity<?> removeSpecialty(
            @PathVariable Integer vetId,
            @PathVariable Integer specId) {

        try {
            vetSpecialtyService.removeSpecialty(vetId, specId);
            return ResponseEntity.ok("Specialty " + specId + " removed from vet " + vetId);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
