package com.Ferramentas.Test;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class UserIT {

    @Autowired
    private RestTestClient restTestClient;

    @Test
    public void createUser() {

        User user = new User("Joana", "pass112");

        restTestClient
                .post()
                .uri("/users")
                .body(user)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(User.class)
                .value(response -> {
                    assertNotNull(response);
                    assertEquals("Joana", response.userName());
                });
    }
}
