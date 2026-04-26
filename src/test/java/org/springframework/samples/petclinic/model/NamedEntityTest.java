package org.springframework.samples.petclinic.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NamedEntityTest {

    @Test
    void getSetName() {
        Specialty entity = new Specialty();
        entity.setName("radiology");
        assertEquals("radiology", entity.getName());
    }

    @Test
    void toString_returnsName() {
        Specialty entity = new Specialty();
        entity.setName("surgery");
        assertEquals("surgery", entity.toString());
    }

    @Test
    void toString_returnsNullWhenNameNull() {
        Specialty entity = new Specialty();
        assertNull(entity.toString());
    }
}
