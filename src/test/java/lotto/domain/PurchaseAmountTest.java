package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PurchaseAmountTest {

    @Test
    @DisplayName("구입 금액으로 로또 개수를 정확히 계산한다")
    void calculateLottoCount() {
        PurchaseAmount amount = new PurchaseAmount("8000");
        assertThat(amount.getLottoCount()).isEqualTo(8);
    }

    @ParameterizedTest
    @ValueSource(strings = {"1001", "1500"})
    @DisplayName("구입 금액이 1000원 단위가 아니면 예외가 발생한다")
    void validateDivisible(String input) {
        assertThatThrownBy(() -> new PurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("구입 금액은 1,000원 단위여야 합니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1000"})
    @DisplayName("구입 금액이 0 이하이면 예외가 발생한다")
    void validatePositive(String input) {
        assertThatThrownBy(() -> new PurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("구입 금액은 0보다 커야 합니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "1 000", "", "200.0"})
    @DisplayName("구입 금액이 숫자가 아니면 예외가 발생한다")
    void validateNumber(String input) {
        assertThatThrownBy(() -> new PurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("구입 금액은 숫자여야 합니다.");
    }
}
