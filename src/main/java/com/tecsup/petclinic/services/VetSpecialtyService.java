package com.tecsup.petclinic.services;

public interface VetSpecialtyService {

    /**
     * Assign a specialty to a vet.
     * Throws IllegalArgumentException if vet or specialty not found.
     * Throws IllegalStateException if the combination already exists.
     */
    void assignSpecialty(Integer vetId, Integer specId);

    /**
     * Remove a specialty from a vet.
     * Throws IllegalArgumentException if vet or specialty not found.
     */
    void removeSpecialty(Integer vetId, Integer specId);
}
