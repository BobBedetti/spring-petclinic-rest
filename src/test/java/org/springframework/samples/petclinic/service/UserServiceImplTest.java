package org.springframework.samples.petclinic.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.samples.petclinic.model.Role;
import org.springframework.samples.petclinic.model.User;
import org.springframework.samples.petclinic.repository.UserRepository;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void saveUser_nullRoles_throwsException() {
        User user = new User();
        user.setUsername("test");
        assertThrows(IllegalArgumentException.class, () -> userService.saveUser(user));
    }

    @Test
    void saveUser_emptyRoles_throwsException() {
        User user = new User();
        user.setUsername("test");
        user.setRoles(new HashSet<>());
        assertThrows(IllegalArgumentException.class, () -> userService.saveUser(user));
    }

    @Test
    void saveUser_roleWithoutPrefix_addsPrefix() {
        User user = new User();
        user.setUsername("test");
        Role role = new Role();
        role.setName("ADMIN");
        Set<Role> roles = new HashSet<>();
        roles.add(role);
        user.setRoles(roles);

        userService.saveUser(user);

        assertEquals("ROLE_ADMIN", role.getName());
        assertEquals(user, role.getUser());
        verify(userRepository).save(user);
    }

    @Test
    void saveUser_roleWithPrefix_keepsPrefix() {
        User user = new User();
        user.setUsername("test");
        Role role = new Role();
        role.setName("ROLE_ADMIN");
        role.setUser(user);
        Set<Role> roles = new HashSet<>();
        roles.add(role);
        user.setRoles(roles);

        userService.saveUser(user);

        assertEquals("ROLE_ADMIN", role.getName());
        verify(userRepository).save(user);
    }

    @Test
    void saveUser_roleWithNullUser_setsUser() {
        User user = new User();
        user.setUsername("test");
        Role role = new Role();
        role.setName("ROLE_VET_ADMIN");
        Set<Role> roles = new HashSet<>();
        roles.add(role);
        user.setRoles(roles);

        userService.saveUser(user);

        assertEquals(user, role.getUser());
        verify(userRepository).save(user);
    }

    @Test
    void saveUser_roleWithExistingUser_keepsUser() {
        User user = new User();
        user.setUsername("test");
        User existingUser = new User();
        existingUser.setUsername("existing");
        Role role = new Role();
        role.setName("ROLE_ADMIN");
        role.setUser(existingUser);
        Set<Role> roles = new HashSet<>();
        roles.add(role);
        user.setRoles(roles);

        userService.saveUser(user);

        assertEquals(existingUser, role.getUser());
        verify(userRepository).save(user);
    }
}
