package lotto.model;

import static org.junit.jupiter.api.Assertions.*;

import lotto.util.LottoConstants;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

class MoneyTest {

    @Test
    @DisplayName("of() 생성 성공 (정상 입력 시)")
    void createMoneySuccessfully() {
        assertDoesNotThrow(() -> Money.of(1000));
    }

    @Test
    @DisplayName("금액이 0 이하일 경우 예외")
    void throwExceptionWhenAmountIsZeroOrNegative() {
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> Money.of(0)),
            () -> assertThrows(IllegalArgumentException.class, () -> Money.of(-1000))
        );
    }

    @Test
    @DisplayName("금액이 PRICE로 나누어 떨어지지 않을 경우 예외")
    void throwExceptionWhenAmountIsNotDivisibleByPrice() {
        int invalidAmount = LottoConstants.PRICE + 1;
        assertThrows(IllegalArgumentException.class, () -> Money.of(invalidAmount));
    }

    @Test
    @DisplayName("ticketCount()가 올바른 수량 반환")
    void ticketCountReturnsCorrectQuantity() {
        Money money = Money.of(3000);
        assertEquals(3, money.ticketCount());
    }

    @Test
    @DisplayName("amount()가 입력값과 동일한 값 반환")
    void amountReturnsInputValue() {
        int inputAmount = 5000;
        Money money = Money.of(inputAmount);
        assertEquals(inputAmount, money.amount());
    }
}
