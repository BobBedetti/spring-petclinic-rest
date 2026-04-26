package org.springframework.samples.petclinic.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OwnerTest {

    private Owner owner;

    @BeforeEach
    void setUp() {
        owner = new Owner();
        owner.setId(1);
        owner.setFirstName("George");
        owner.setLastName("Franklin");
        owner.setAddress("110 W. Liberty St.");
        owner.setCity("Madison");
        owner.setTelephone("6085551023");
    }

    @Test
    void getSetAddress() {
        assertEquals("110 W. Liberty St.", owner.getAddress());
        owner.setAddress("New Address");
        assertEquals("New Address", owner.getAddress());
    }

    @Test
    void getSetCity() {
        assertEquals("Madison", owner.getCity());
        owner.setCity("NewCity");
        assertEquals("NewCity", owner.getCity());
    }

    @Test
    void getSetTelephone() {
        assertEquals("6085551023", owner.getTelephone());
        owner.setTelephone("1234567890");
        assertEquals("1234567890", owner.getTelephone());
    }

    @Test
    void getPets_initiallyEmpty() {
        List<Pet> pets = owner.getPets();
        assertTrue(pets.isEmpty());
    }

    @Test
    void getPets_sortedByName() {
        Pet zara = new Pet();
        zara.setName("Zara");
        Pet alpha = new Pet();
        alpha.setName("Alpha");
        owner.addPet(zara);
        owner.addPet(alpha);
        List<Pet> pets = owner.getPets();
        assertEquals("Alpha", pets.get(0).getName());
        assertEquals("Zara", pets.get(1).getName());
    }

    @Test
    void getPets_returnsUnmodifiableList() {
        Pet pet = new Pet();
        pet.setName("Buddy");
        owner.addPet(pet);
        assertThrows(UnsupportedOperationException.class, () -> owner.getPets().add(new Pet()));
    }

    @Test
    void setPets_replaces() {
        Pet p1 = new Pet();
        p1.setName("A");
        Pet p2 = new Pet();
        p2.setName("B");
        owner.setPets(List.of(p1, p2));
        assertEquals(2, owner.getPets().size());
    }

    @Test
    void addPet_setsOwner() {
        Pet pet = new Pet();
        pet.setName("Buddy");
        owner.addPet(pet);
        assertEquals(owner, pet.getOwner());
        assertEquals(1, owner.getPets().size());
    }

    @Test
    void getPetByName_found() {
        Pet pet = new Pet();
        pet.setName("Leo");
        owner.addPet(pet);
        assertEquals(pet, owner.getPet("Leo"));
    }

    @Test
    void getPetByName_caseInsensitive() {
        Pet pet = new Pet();
        pet.setName("Leo");
        owner.addPet(pet);
        assertEquals(pet, owner.getPet("LEO"));
    }

    @Test
    void getPetByName_notFound() {
        assertNull(owner.getPet("NonExistent"));
    }

    @Test
    void getPetByNameIgnoreNew_existingPet() {
        Pet pet = new Pet();
        pet.setId(10);
        pet.setName("Buddy");
        owner.addPet(pet);
        assertEquals(pet, owner.getPet("Buddy", true));
    }

    @Test
    void getPetByNameIgnoreNew_newPetIgnored() {
        Pet pet = new Pet();
        pet.setName("Buddy");
        owner.addPet(pet);
        assertNull(owner.getPet("Buddy", true));
    }

    @Test
    void getPetByNameIgnoreNew_newPetNotIgnored() {
        Pet pet = new Pet();
        pet.setName("Buddy");
        owner.addPet(pet);
        assertEquals(pet, owner.getPet("Buddy", false));
    }

    @Test
    void getPetById_found() {
        Pet pet = new Pet();
        pet.setId(5);
        pet.setName("Leo");
        owner.addPet(pet);
        assertEquals(pet, owner.getPet(5));
    }

    @Test
    void getPetById_notFound() {
        assertNull(owner.getPet(999));
    }

    @Test
    void toString_containsFields() {
        String str = owner.toString();
        assertTrue(str.contains("Franklin"));
        assertTrue(str.contains("George"));
        assertTrue(str.contains("Madison"));
    }
}
