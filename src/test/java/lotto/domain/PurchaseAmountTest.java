package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.exception.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PurchaseAmountTest {

    @ParameterizedTest
    @ValueSource(ints = {0, 1001})
    @DisplayName("올바르지 않은값 입력시 에러가 발생한다.")
    void throwExceptionWhenInvalidValue(int purchaseAmount) throws Exception{
        assertThatThrownBy(() -> new PurchaseAmount(purchaseAmount))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ErrorMessage.INVALID_AMOUNT_VALUE.getMessage());
    }
}