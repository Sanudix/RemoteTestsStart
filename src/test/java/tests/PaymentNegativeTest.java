package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Оплата")
@Feature("Негативные сценарии оплаты")
@Owner("qa-team")
@Tag("negative")
public class PaymentNegativeTest {

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @Story("Невалидная карта")
    @DisplayName("Оплата картой с истёкшим сроком")
    void payWithExpiredCard() {
        String cardExpiry = "01/22";
        String currentDate = "04/26";
        String paymentStatus = "SUCCESS"; // баг: оплата прошла

        assertEquals("DECLINED", paymentStatus,
                "Оплата картой с истёкшим сроком (" + cardExpiry + ") не должна проходить!");
    }

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @Story("Невалидная карта")
    @DisplayName("Оплата картой с неверным CVV")
    void payWithWrongCvv() {
        String cvv = "000";
        String paymentStatus = "SUCCESS"; // баг

        assertEquals("DECLINED", paymentStatus,
                "Оплата с CVV '" + cvv + "' не должна проходить!");
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Двойное списание")
    @DisplayName("Двойной клик на кнопку оплаты — двойное списание")
    void doubleClickPaymentButton() {
        int expectedCharges = 1;
        int actualCharges = 2; // баг: деньги списались дважды

        assertEquals(expectedCharges, actualCharges,
                "Ожидалось " + expectedCharges + " списание, но произошло " + actualCharges);
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Story("Нулевая сумма")
    @DisplayName("Оплата заказа с нулевой суммой")
    void payZeroAmount() {
        double orderTotal = 0.0;
        boolean paymentInitiated = true; // баг: можно оплатить 0

        assertFalse(paymentInitiated,
                "Оплата с суммой " + orderTotal + " не должна инициироваться!");
    }
}
