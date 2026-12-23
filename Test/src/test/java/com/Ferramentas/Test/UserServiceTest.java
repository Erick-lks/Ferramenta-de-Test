package com.Ferramentas.Test;


import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {

    private UserService userService = new UserService();

//Cenarios de Test
    @Test
    public void createUser_ReturnsUsers(){

        // ARRANGE
      User userTest = new User("Joana", "pass123");

      //ACT
     List<User> users = userService.create(userTest);

     //Assert
     assertEquals(1 , users.size());
     assertEquals(userTest, users.get(0));

    }

    @Test
    public void createUser_dontSameName_ThowsException(){
        User userTest = new User("Joana", "pass123");

        userService.create(userTest);

        assertThrows(RuntimeException.class, () ->
                userService.create(userTest)
                );

    }
}
