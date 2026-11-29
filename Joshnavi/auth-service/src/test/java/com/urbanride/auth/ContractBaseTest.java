package com.urbanride.auth;

import com.urbanride.auth.controller.AuthController;
import com.urbanride.auth.repository.UserRepository;
import com.urbanride.auth.service.AuthService;
import io.restassured.module.mockmvc.RestAssuredMockMvc;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

/**
 * CO4 - Contract Testing base class.
 * spring-cloud-contract-maven-plugin generates test classes from
 * src/test/resources/contracts/** that extend this class.
 *
 * Uses @WebMvcTest (sliced) so JwtUtil and DataSource beans are never
 * instantiated - they are not needed to verify HTTP-level contracts.
 */
@WebMvcTest(AuthController.class)
@AutoConfigureMockMvc(addFilters = false)
public abstract class ContractBaseTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuthService authService;

    @MockBean
    private UserRepository userRepository;

    @BeforeEach
    public void setup() {
        when(authService.login(anyString(), anyString()))
                .thenReturn(Map.of("token", "generated-jwt-token", "message", "Login successful"));

        RestAssuredMockMvc.mockMvc(mockMvc);
    }
}
