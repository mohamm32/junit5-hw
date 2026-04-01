package main.najah.test;

import main.najah.code.UserService;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class TestUserService {

    UserService userService;

    @BeforeEach
    void setup() {
        userService = new UserService();
    }

    @Test
    @DisplayName("valid email")
    void testValidEmail() {
        assertTrue(userService.isValidEmail("test@gmail.com"));
    }

    @Test
    @DisplayName("invalid email")
    void testInvalidEmail() {
        assertFalse(userService.isValidEmail("testgmail.com"));
    }

    @Test
    @DisplayName("valid authentication")
    void testValidAuthentication() {
        assertTrue(userService.authenticate("admin", "1234"));
    }

    @Test
    @DisplayName("invalid authentication")
    void testInvalidAuthentication() {
        assertFalse(userService.authenticate("user", "0000"));
    }

    @Test
    @Timeout(1)
    void testTimeout() {
        userService.authenticate("admin", "1234");
    }
}