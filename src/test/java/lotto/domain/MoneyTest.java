package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class MoneyTest {
    private static final String ERROR_TAG = "[ERROR]";
    private static final int VALID_AMOUNT = 1_000;
    private static final int INVALID_NEGATIVE = -VALID_AMOUNT;
    private static final int INVALID_NOT_MULTIPLE = 1_500;


    @Test
    @DisplayName("정상 생성 테스트")
    void create() {
        Money money = Money.from(VALID_AMOUNT);
        assertThat(money).isEqualTo(Money.from(VALID_AMOUNT));
    }

    @Test
    @DisplayName("0 미만 예외 발생")
    void failNegative() {
        assertMoneyException(INVALID_NEGATIVE);
    }

    @Test
    @DisplayName("금액 단위(1000) 예외 발생")
    void failNotMultipleOf1000() {
        assertMoneyException(INVALID_NOT_MULTIPLE);
    }

    private void assertMoneyException(int amount) {
        assertThatThrownBy(() -> Money.from(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ERROR_TAG);
    }
}