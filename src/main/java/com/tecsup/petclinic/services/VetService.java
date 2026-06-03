package com.tecsup.petclinic.services;

public interface VetService {

    void assignSpecialty(Integer vetId, Integer specialtyId);

    void removeSpecialty(Integer vetId, Integer specialtyId);

    boolean hasSpecialty(Integer vetId, Integer specialtyId);
}
