package org.springframework.samples.petclinic.model;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void getSetUsername() {
        User user = new User();
        user.setUsername("admin");
        assertEquals("admin", user.getUsername());
    }

    @Test
    void getSetPassword() {
        User user = new User();
        user.setPassword("secret");
        assertEquals("secret", user.getPassword());
    }

    @Test
    void getSetEnabled() {
        User user = new User();
        user.setEnabled(true);
        assertTrue(user.getEnabled());
    }

    @Test
    void getSetRoles() {
        User user = new User();
        Set<Role> roles = new HashSet<>();
        Role role = new Role();
        role.setName("ROLE_ADMIN");
        roles.add(role);
        user.setRoles(roles);
        assertEquals(1, user.getRoles().size());
    }

    @Test
    void addRole_createsSetWhenNull() {
        User user = new User();
        user.addRole("ROLE_ADMIN");
        assertNotNull(user.getRoles());
        assertEquals(1, user.getRoles().size());
    }

    @Test
    void addRole_addsToExistingSet() {
        User user = new User();
        user.addRole("ROLE_ADMIN");
        user.addRole("ROLE_USER");
        assertEquals(2, user.getRoles().size());
    }
}
