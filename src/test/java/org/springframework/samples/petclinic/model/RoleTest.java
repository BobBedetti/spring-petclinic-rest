package org.springframework.samples.petclinic.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoleTest {

    @Test
    void getSetUser() {
        Role role = new Role();
        User user = new User();
        user.setUsername("admin");
        role.setUser(user);
        assertEquals("admin", role.getUser().getUsername());
    }

    @Test
    void getSetName() {
        Role role = new Role();
        role.setName("ROLE_ADMIN");
        assertEquals("ROLE_ADMIN", role.getName());
    }
}
