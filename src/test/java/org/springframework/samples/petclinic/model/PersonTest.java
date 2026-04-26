package org.springframework.samples.petclinic.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    @Test
    void getSetFirstName() {
        Owner person = new Owner();
        person.setFirstName("John");
        assertEquals("John", person.getFirstName());
    }

    @Test
    void getSetLastName() {
        Owner person = new Owner();
        person.setLastName("Doe");
        assertEquals("Doe", person.getLastName());
    }
}
