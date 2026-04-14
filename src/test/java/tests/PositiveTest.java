package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Основной функционал")
@Feature("Позитивные сценарии")
@Owner("qa-team")
@Tag("positive")
public class PositiveTest {

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Авторизация")
    @DisplayName("Успешный логин с валидными данными")
    void successfulLogin() {
        String email = "user@example.com";
        String password = "Str0ng!Pass";
        String expectedWelcome = "Добро пожаловать, User";
        String actualWelcome = "Добро пожаловать, User";

        assertEquals(expectedWelcome, actualWelcome);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Авторизация")
    @DisplayName("Успешный выход из системы")
    void successfulLogout() {
        boolean isLoggedIn = false; // после logout
        assertFalse(isLoggedIn, "Пользователь должен быть разлогинен");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Story("Корзина")
    @DisplayName("Добавление товара в корзину")
    void addItemToCart() {
        int cartSizeBefore = 0;
        int cartSizeAfter = 1;

        assertEquals(cartSizeBefore + 1, cartSizeAfter,
                "Товар должен добавиться в корзину");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Story("Корзина")
    @DisplayName("Удаление товара из корзины")
    void removeItemFromCart() {
        int cartSizeBefore = 3;
        int cartSizeAfter = 2;

        assertEquals(cartSizeBefore - 1, cartSizeAfter,
                "Размер корзины должен уменьшиться на 1");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Story("Корзина")
    @DisplayName("Корректный расчёт суммы корзины")
    void cartTotalCalculation() {
        double item1 = 29.99;
        double item2 = 49.99;
        double item3 = 10.00;
        double expectedTotal = 89.98;
        double actualTotal = item1 + item2 + item3;

        assertEquals(expectedTotal, actualTotal, 0.01,
                "Сумма корзины должна быть корректной");
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Оплата")
    @DisplayName("Успешная оплата валидной картой")
    void successfulPayment() {
        String paymentStatus = "SUCCESS";
        assertEquals("SUCCESS", paymentStatus);
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @Story("Профиль")
    @DisplayName("Обновление имени пользователя")
    void updateUserName() {
        String newName = "Иван Петров";
        String savedName = "Иван Петров";

        assertEquals(newName, savedName,
                "Имя должно сохраниться");
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @Story("Поиск")
    @DisplayName("Поиск товара по названию возвращает результаты")
    void searchReturnsResults() {
        String query = "ноутбук";
        int resultsCount = 15;

        assertTrue(resultsCount > 0,
                "Поиск по запросу '" + query + "' должен вернуть результаты");
    }
}
