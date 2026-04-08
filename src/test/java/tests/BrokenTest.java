package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Основной функционал")
@Feature("Тесты с ошибками (Broken)")
@Owner("qa-team")
public class BrokenTest {

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("API")
    @DisplayName("Получение данных пользователя — NPE в ответе")
    void getUserDataNullPointer() {
        String userData = null;
        // Симулируем NullPointerException — в Allure это будет "broken"
        int length = userData.length();
    }

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @Story("API")
    @DisplayName("Подключение к БД — таймаут")
    void databaseConnectionTimeout() {
        throw new RuntimeException("java.sql.SQLException: Connection timed out after 30000ms");
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Файлы")
    @DisplayName("Загрузка файла — IOException")
    void fileUploadIOException() {
        throw new java.io.UncheckedIOException(
                new java.io.IOException("Disk full: /tmp has 0 bytes available"));
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Story("API")
    @DisplayName("Парсинг JSON ответа — некорректный формат")
    void jsonParsingError() {
        String malformedJson = "{name: broken}";
        // Симулируем ошибку парсинга
        throw new IllegalStateException(
                "Failed to parse API response: Unexpected character 'n' at position 1");
    }
}
