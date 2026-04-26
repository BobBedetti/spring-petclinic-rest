package org.springframework.samples.petclinic.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaseEntityTest {

    @Test
    void isNew_trueWhenIdNull() {
        PetType entity = new PetType();
        assertTrue(entity.isNew());
        assertNull(entity.getId());
    }

    @Test
    void isNew_falseWhenIdSet() {
        PetType entity = new PetType();
        entity.setId(1);
        assertFalse(entity.isNew());
        assertEquals(1, entity.getId());
    }
}
