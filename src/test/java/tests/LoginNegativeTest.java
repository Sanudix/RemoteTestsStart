package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Авторизация")
@Feature("Негативные сценарии логина")
@Owner("qa-team")
@Tag("negative")
public class LoginNegativeTest {

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Пустые поля")
    @DisplayName("Логин с пустым email — должна быть ошибка валидации")
    void loginWithEmptyEmail() {
        String email = "";
        String password = "secret123";

        // Имитируем проверку: ожидаем что пустой email НЕ пройдёт,
        // но "система" пропускает — тест падает
        boolean loginAllowed = true; // баг: система разрешила логин
        assertFalse(loginAllowed,
                "Логин с пустым email не должен быть разрешён, но система пропустила!");
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Пустые поля")
    @DisplayName("Логин с пустым паролем — должна быть ошибка валидации")
    void loginWithEmptyPassword() {
        String email = "user@example.com";
        String password = "";

        boolean loginAllowed = true; // баг
        assertFalse(loginAllowed,
                "Логин с пустым паролем не должен быть разрешён!");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Story("Неверные данные")
    @DisplayName("Логин с некорректным форматом email")
    void loginWithInvalidEmailFormat() {
        String email = "not-an-email";
        String expectedError = "Неверный формат email";
        String actualError = ""; // баг: ошибка не отображается

        assertEquals(expectedError, actualError,
                "Ожидалась ошибка валидации email, но её нет!");
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @Story("Неверные данные")
    @DisplayName("Логин с SQL-инъекцией в поле email")
    void loginWithSqlInjectionInEmail() {
        String email = "' OR 1=1 --";
        String expectedResponse = "Неверный формат email";
        String actualResponse = "Добро пожаловать, admin"; // баг: инъекция сработала

        assertEquals(expectedResponse, actualResponse,
                "SQL-инъекция не должна проходить!");
    }
}
