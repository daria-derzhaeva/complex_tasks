package task_2;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class UserValidatorTest {
    private final UserValidator validator = new UserValidator();

    @BeforeEach
    void enableValidation() {
        UserValidator.validationEnabled = true;
    }

    @Test
    void testValidUser() {
        User user = new User("Daria", 26, "derjaeva@example.com");
        assertDoesNotThrow(() -> validator.validate(user));
    }

    @Test
    void testInvalidNameEmpty() {
        User user = new User("", 25, "test@example.com");
    }

    @Test
    void testInvalidNameLowercase() {
        User user = new User("daria", 24, "test@mail.ru");
        assertThrows(InvalidUserException.class, () -> validator.validate(user));
    }

    @Test
    void testInvalidAgeTooYoung() {
        User user = new User("Daniil", 10, "email@gmail.com");
        assertThrows(InvalidUserException.class, () -> validator.validate(user));
    }

    @Test
    void testInvalidAgeTooLong() {
        User user = new User("Tom", 200, "email@gmail.com");
        assertThrows(InvalidUserException.class, () -> validator.validate(user));
    }

    @Test
    void testInvalidEmail() {
        User user = new User("Daria", 30, "ivalid*email");
        assertThrows(InvalidUserException.class, () -> validator.validate(user));
    }

    @Test
    void testValidationDisabled() {
        UserValidator.validationEnabled = false;
        User user = new User("daria", 10, "opp@");
        assertDoesNotThrow(() -> validator.validate(user));
    }


}
