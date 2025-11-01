package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

class PurchaseAmountTest {

    @DisplayName("구입 금액이 1,000원 단위가 아니면 예외가 발생한다")
    @ParameterizedTest(name = "입력값: {0}")
    @ValueSource(ints = {1500, 2500})
    void throwExceptionWhenAmountIsNotMultipleOfUnit(int input) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> PurchaseAmount.from(input))
                .withMessage("[ERROR] 구입 금액은 1,000원 단위로 입력해야 합니다.");
    }

    @DisplayName("구입 금액이 1,000원 미만이면 예외가 발생한다")
    @ParameterizedTest(name = "입력값: {0}")
    @ValueSource(ints = {0, -1000, 500})
    void throwExceptionWhenAmountBelowMinimum(int input) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> PurchaseAmount.from(input))
                .withMessage("[ERROR] 구입 금액은 1,000원 이상이어야 합니다.");
    }
}
