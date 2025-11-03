package lotto.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import lotto.exception.LottoErrorType;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MoneyTest {
    @Test
    @DisplayName("유효한 금액(양수, 1000원 단위)으로 Money 객체를 생성한다")
    void createMoney_WithValidAmount() {
        // Given
        int validMoney = 5000;

        // When
        Money money = new Money(validMoney);

        // Then
        assertThat(money.toBigDecimal()).isEqualTo(new BigDecimal(validMoney));
    }

    @Test
    @DisplayName("음수 금액으로 Money 생성 시 예외가 발생하며 올바른 메시지를 포함한다")
    void createMoney_WithNegativeAmount_ShouldThrowException() {
        // Given
        int negativeMoney = -1000;

        // When & Then
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> new Money(negativeMoney));
        assertThat(e.getMessage()).isEqualTo(LottoErrorType.MONEY_INVALID_VALUE.getMessage());
    }

    @Test
    @DisplayName("1000원 단위가 아닌 금액으로 Money 생성 시 예외가 발생하며 올바른 메시지를 포함한다")
    void createMoney_WithNonMultipleOfThousand_ShouldThrowException() {
        // Given
        int invalidMoney = 1500;

        // When & Then
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> new Money(invalidMoney));
        assertThat(e.getMessage()).isEqualTo(LottoErrorType.MONEY_INVALID_VALUE.getMessage());
    }

}