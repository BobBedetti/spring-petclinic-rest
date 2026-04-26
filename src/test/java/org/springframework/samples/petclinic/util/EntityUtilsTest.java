package org.springframework.samples.petclinic.util;

import org.junit.jupiter.api.Test;
import org.springframework.orm.ObjectRetrievalFailureException;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EntityUtilsTest {

    @Test
    void getById_found() {
        Pet pet = new Pet();
        pet.setId(1);
        pet.setName("Leo");
        List<Pet> pets = List.of(pet);
        Pet result = EntityUtils.getById(pets, Pet.class, 1);
        assertEquals("Leo", result.getName());
    }

    @Test
    void getById_notFound_throwsException() {
        List<Pet> pets = new ArrayList<>();
        assertThrows(ObjectRetrievalFailureException.class,
            () -> EntityUtils.getById(pets, Pet.class, 99));
    }

    @Test
    void getById_wrongId_throwsException() {
        Pet pet = new Pet();
        pet.setId(1);
        List<Pet> pets = List.of(pet);
        assertThrows(ObjectRetrievalFailureException.class,
            () -> EntityUtils.getById(pets, Pet.class, 2));
    }
}
