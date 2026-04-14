package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Регистрация")
@Feature("Негативные сценарии регистрации")
@Owner("qa-team")
@Tag("negative")
public class RegistrationNegativeTest {

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Дубликат пользователя")
    @DisplayName("Регистрация с уже существующим email")
    void registerWithExistingEmail() {
        String email = "existing@example.com";
        int usersBeforeRegistration = 10;
        int usersAfterRegistration = 11; // баг: дубликат создан

        assertEquals(usersBeforeRegistration, usersAfterRegistration,
                "Не должен был создаться дубликат пользователя!");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Story("Валидация пароля")
    @DisplayName("Регистрация с коротким паролем (3 символа)")
    void registerWithShortPassword() {
        String password = "abc";
        int minLength = 8;

        assertTrue(password.length() >= minLength,
                "Пароль '" + password + "' слишком короткий (" +
                        password.length() + " < " + minLength + "), но система приняла!");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Story("Валидация пароля")
    @DisplayName("Регистрация с паролем без спецсимволов")
    void registerWithPasswordWithoutSpecialChars() {
        String password = "simplepassword123";
        boolean hasSpecialChar = password.matches(".*[!@#$%^&*].*");

        assertTrue(hasSpecialChar,
                "Пароль без спецсимволов не должен приниматься!");
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @Story("Валидация имени")
    @DisplayName("Регистрация с именем длиной 300 символов")
    void registerWithExtremelyLongName() {
        String name = "A".repeat(300);
        int maxLength = 100;

        assertTrue(name.length() <= maxLength,
                "Имя длиной " + name.length() + " символов не должно приниматься!");
    }
}
