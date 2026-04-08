package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Основной функционал")
@Feature("Пропущенные тесты (Skipped)")
@Owner("qa-team")
public class SkippedTest {

    @Test
    @Disabled("Фича ещё не реализована — JIRA-1234")
    @Severity(SeverityLevel.NORMAL)
    @Story("Уведомления")
    @DisplayName("Push-уведомление при смене статуса заказа")
    void pushNotificationOnOrderStatusChange() {
        // не выполнится
        assertTrue(true);
    }

    @Test
    @Disabled("Блокер в API платёжной системы — JIRA-5678")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Оплата")
    @DisplayName("Оплата через Apple Pay")
    void applePayPayment() {
        assertTrue(true);
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Story("Интеграция")
    @DisplayName("Интеграция с внешним сервисом доставки")
    void externalDeliveryServiceIntegration() {
        // Пропуск через Assumptions — тоже отобразится как skipped
        Assumptions.assumeTrue(false,
                "Внешний сервис доставки недоступен в тестовом окружении");
        assertTrue(true);
    }

    @Test
    @Disabled("Ожидаем фикса бэкенда — переезд на новый API v3")
    @Severity(SeverityLevel.MINOR)
    @Story("Профиль")
    @DisplayName("Загрузка аватара через drag-and-drop")
    void avatarDragAndDropUpload() {
        assertTrue(true);
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Story("Интеграция")
    @DisplayName("Синхронизация с CRM — только для staging")
    @EnabledIfEnvironmentVariable(named = "TEST_ENV", matches = "staging")
    void crmSyncOnlyOnStaging() {
        // Пропустится если TEST_ENV != staging
        assertTrue(true);
    }
}
