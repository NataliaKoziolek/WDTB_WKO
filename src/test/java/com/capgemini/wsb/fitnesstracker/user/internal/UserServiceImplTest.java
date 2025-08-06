package com.capgemini.wsb.fitnesstracker.user.internal;

import com.capgemini.wsb.fitnesstracker.user.api.User;


import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class UserServiceImplTest {

    @Autowired
    private UserServiceImpl userService;

    @MockBean
    private UserRepository userRepository;

    private User user1 = new User("Jan", "Kowalski", LocalDate.of(1990, 5, 15), "jan.kowalski@gmail.com");
    private User user2 = new User("Anna", "Nowak", LocalDate.of(1985, 9, 20), "anna.nowak@gmail.com");


    @Test
    public void testCreateUser() {

        when(userRepository.save(user1)).thenReturn(user1);

        User createdUser = userService.createUser(user1);

        assertEquals(user1, createdUser);
        verify(userRepository, times(1)).save(user1);
    }

    @Test
    public void testFindAllUsers() {

        List<User> users = Arrays.asList(user1, user2);
        when(userRepository.findAll()).thenReturn(users);

        List<User> foundUsers = userService.findAllUsers();

        assertEquals(users.size(), foundUsers.size());
        assertEquals(users, foundUsers);

    }

    @Test
    public void testDeleteUser() {

        when(userRepository.findById(1L)).thenReturn(Optional.of(user1));

        userService.deleteUser(1L);

        verify(userRepository).deleteById(1L);
    }

    @Test
    public void testUpdateUser() {

        Long userId = 1L;
        User updatedUser = new User("Janusz", "Nowak", LocalDate.of(1988, 3, 20), "janusz.nowak@gmail.com");

        when(userRepository.findById(userId)).thenReturn(Optional.of(user1));

        userService.updateUser(userId, updatedUser);

        assertEquals(updatedUser.getFirstName(), user1.getFirstName());
        assertEquals(updatedUser.getLastName(), user1.getLastName());
        assertEquals(updatedUser.getBirthdate(), user1.getBirthdate());
        assertEquals(updatedUser.getEmail(), user1.getEmail());

        verify(userRepository, times(1)).save(user1);
    }

    @Test
    public void testFindUsersByFragment() {
        String fragment = "jan";

        List<User> users = Arrays.asList(user1);
        when(userRepository.findByFragmentIgnoreCase(anyString())).thenReturn(users);

        List<User> foundUsers = userService.findUsersByFragment(fragment);

        assertEquals(users.size(), foundUsers.size());
        assertTrue(foundUsers.contains(user1));

        verify(userRepository, times(1)).findByFragmentIgnoreCase(fragment);
    }



    @Test
    public void testFindUserByFirstNameAndLastName() {

        when(userRepository.findByFirstNameAndLastName(eq("Jan"), eq("Kowalski")))
                .thenReturn(Optional.of(user1));

        Optional<User> foundUser = userService.findUserByFirstNameAndLastName("Jan", "Kowalski");

        assertTrue(foundUser.isPresent());
        assertEquals(user1, foundUser.get());
    }
}