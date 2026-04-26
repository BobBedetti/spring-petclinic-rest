package org.springframework.samples.petclinic.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PetTest {

    private Pet pet;
    private PetType petType;

    @BeforeEach
    void setUp() {
        petType = new PetType();
        petType.setId(1);
        petType.setName("cat");

        pet = new Pet();
        pet.setId(1);
        pet.setName("Leo");
        pet.setBirthDate(LocalDate.of(2020, 1, 1));
        pet.setType(petType);
    }

    @Test
    void getSetBirthDate() {
        assertEquals(LocalDate.of(2020, 1, 1), pet.getBirthDate());
        pet.setBirthDate(LocalDate.of(2021, 6, 15));
        assertEquals(LocalDate.of(2021, 6, 15), pet.getBirthDate());
    }

    @Test
    void getSetType() {
        assertEquals(petType, pet.getType());
        PetType newType = new PetType();
        newType.setName("dog");
        pet.setType(newType);
        assertEquals("dog", pet.getType().getName());
    }

    @Test
    void getSetOwner() {
        Owner owner = new Owner();
        owner.setId(1);
        pet.setOwner(owner);
        assertEquals(owner, pet.getOwner());
    }

    @Test
    void getVisits_initiallyEmpty() {
        assertTrue(pet.getVisits().isEmpty());
    }

    @Test
    void getVisits_sortedByDateDescending() {
        Visit v1 = new Visit();
        v1.setDate(LocalDate.of(2020, 1, 1));
        v1.setDescription("first");
        Visit v2 = new Visit();
        v2.setDate(LocalDate.of(2022, 6, 15));
        v2.setDescription("second");
        pet.addVisit(v1);
        pet.addVisit(v2);
        List<Visit> visits = pet.getVisits();
        assertEquals(LocalDate.of(2022, 6, 15), visits.get(0).getDate());
        assertEquals(LocalDate.of(2020, 1, 1), visits.get(1).getDate());
    }

    @Test
    void getVisits_returnsUnmodifiableList() {
        Visit v = new Visit();
        v.setDate(LocalDate.now());
        v.setDescription("test");
        pet.addVisit(v);
        assertThrows(UnsupportedOperationException.class, () -> pet.getVisits().add(new Visit()));
    }

    @Test
    void setVisits_replaces() {
        Visit v1 = new Visit();
        v1.setDate(LocalDate.now());
        v1.setDescription("a");
        Visit v2 = new Visit();
        v2.setDate(LocalDate.now());
        v2.setDescription("b");
        pet.setVisits(List.of(v1, v2));
        assertEquals(2, pet.getVisits().size());
    }

    @Test
    void addVisit_setsPet() {
        Visit v = new Visit();
        v.setDate(LocalDate.now());
        v.setDescription("checkup");
        pet.addVisit(v);
        assertEquals(pet, v.getPet());
        assertEquals(1, pet.getVisits().size());
    }
}
