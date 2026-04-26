package org.springframework.samples.petclinic.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class VetTest {

    private Vet vet;

    @BeforeEach
    void setUp() {
        vet = new Vet();
        vet.setId(1);
        vet.setFirstName("James");
        vet.setLastName("Carter");
    }

    @Test
    void getSpecialties_initiallyEmpty() {
        assertTrue(vet.getSpecialties().isEmpty());
        assertEquals(0, vet.getNrOfSpecialties());
    }

    @Test
    void addSpecialty_increases() {
        Specialty s = new Specialty();
        s.setName("radiology");
        vet.addSpecialty(s);
        assertEquals(1, vet.getNrOfSpecialties());
        assertEquals("radiology", vet.getSpecialties().get(0).getName());
    }

    @Test
    void getSpecialties_sortedByName() {
        Specialty s1 = new Specialty();
        s1.setName("surgery");
        Specialty s2 = new Specialty();
        s2.setName("dentistry");
        vet.addSpecialty(s1);
        vet.addSpecialty(s2);
        List<Specialty> specs = vet.getSpecialties();
        assertEquals("dentistry", specs.get(0).getName());
        assertEquals("surgery", specs.get(1).getName());
    }

    @Test
    void getSpecialties_returnsUnmodifiableList() {
        Specialty s = new Specialty();
        s.setName("radiology");
        vet.addSpecialty(s);
        assertThrows(UnsupportedOperationException.class, () -> vet.getSpecialties().add(new Specialty()));
    }

    @Test
    void setSpecialties_replaces() {
        Specialty s1 = new Specialty();
        s1.setName("a");
        Specialty s2 = new Specialty();
        s2.setName("b");
        vet.setSpecialties(List.of(s1, s2));
        assertEquals(2, vet.getNrOfSpecialties());
    }

    @Test
    void clearSpecialties_empties() {
        Specialty s = new Specialty();
        s.setName("radiology");
        vet.addSpecialty(s);
        assertEquals(1, vet.getNrOfSpecialties());
        vet.clearSpecialties();
        assertEquals(0, vet.getNrOfSpecialties());
    }
}
