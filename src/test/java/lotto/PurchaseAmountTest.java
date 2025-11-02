package lotto;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.domain.PurchaseAmount;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PurchaseAmountTest {
    @DisplayName("구매 금액이 1000 으로 나누어 떨어지지 않으면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {1234, 1001, 1002, 900, 1234382})
    void 천원으로_나누어_떨어지지_않으면_예외가_발생한다(int value) {
        assertThatThrownBy(() -> PurchaseAmount.from(value))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구매 금액이 양수 최솟값 미만 일 경우 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {-100, -1, 0})
    void 범위를_벗어다면_예외가_발생한다(int value) {
        assertThatThrownBy(() -> PurchaseAmount.from(value))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
