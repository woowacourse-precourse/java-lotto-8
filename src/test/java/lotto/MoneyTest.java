package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MoneyTest {

    @DisplayName("구입 금액이 1000원 단위가 아니면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {1500, 200, 1001})
    void createMoneyWithInvalidUnit(int amount) {
        assertThatThrownBy(() -> new Money(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
    }

    @DisplayName("구입 금액이 0 이하의 금액이면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {0, -1000})
    void createMoneyWithNonPositiveAmount(int amount) {
        assertThatThrownBy(() -> new Money(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입 금액은 0보다 커야 합니다.");
    }

    @DisplayName("구입 금액에 따른 로또 개수를 정확히 계산한다.")
    @ParameterizedTest
    @CsvSource(value = {"1000, 1", "8000, 8", "14000, 14"})
    void checkLottoCountCalculation(int amount, int expectedCount) {
        Money money = new Money(amount);
        assertThat(money.getLottoCount()).isEqualTo(expectedCount);
    }
}