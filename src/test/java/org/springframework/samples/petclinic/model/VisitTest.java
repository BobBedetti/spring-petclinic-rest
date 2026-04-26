package org.springframework.samples.petclinic.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class VisitTest {

    @Test
    void defaultDate_isToday() {
        Visit visit = new Visit();
        assertEquals(LocalDate.now(), visit.getDate());
    }

    @Test
    void getSetDate() {
        Visit visit = new Visit();
        LocalDate date = LocalDate.of(2023, 3, 15);
        visit.setDate(date);
        assertEquals(date, visit.getDate());
    }

    @Test
    void getSetDescription() {
        Visit visit = new Visit();
        visit.setDescription("annual checkup");
        assertEquals("annual checkup", visit.getDescription());
    }

    @Test
    void getSetPet() {
        Visit visit = new Visit();
        Pet pet = new Pet();
        pet.setId(1);
        visit.setPet(pet);
        assertEquals(pet, visit.getPet());
    }
}
