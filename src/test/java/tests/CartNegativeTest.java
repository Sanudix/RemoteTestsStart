package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Epic("Корзина")
@Feature("Негативные сценарии корзины")
@Owner("qa-team")
@Tag("negative")
public class CartNegativeTest {

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Отрицательное количество")
    @DisplayName("Добавление товара с отрицательным количеством")
    void addItemWithNegativeQuantity() {
        int quantity = -5;
        double pricePerItem = 100.0;
        double totalPrice = quantity * pricePerItem; // -500

        assertTrue(totalPrice >= 0,
                "Итоговая цена не может быть отрицательной: " + totalPrice);
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Story("Превышение остатка")
    @DisplayName("Добавление товара больше, чем на складе")
    void addMoreItemsThanInStock() {
        int stock = 5;
        int requestedQuantity = 999;
        int actuallyAdded = 999; // баг: система добавила всё

        assertTrue(actuallyAdded <= stock,
                "Добавлено " + actuallyAdded + " штук, но на складе только " + stock);
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Story("Применение купона")
    @DisplayName("Применение просроченного купона")
    void applyExpiredCoupon() {
        String coupon = "SAVE50";
        String couponExpiry = "2023-01-01";
        double discountApplied = 50.0; // баг: скидка применилась

        assertEquals(0.0, discountApplied,
                "Просроченный купон '" + coupon + "' не должен давать скидку!");
    }

    @Test
    @Severity(SeverityLevel.MINOR)
    @Story("Применение купона")
    @DisplayName("Применение двух купонов одновременно")
    void applyTwoCouponsSimultaneously() {
        double discount1 = 20.0;
        double discount2 = 30.0;
        double totalDiscount = discount1 + discount2; // 50%
        double maxAllowedDiscount = 30.0;

        assertTrue(totalDiscount <= maxAllowedDiscount,
                "Суммарная скидка " + totalDiscount + "% превышает максимум " + maxAllowedDiscount + "%");
    }
}
