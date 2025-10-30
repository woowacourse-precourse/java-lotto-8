package lotto.domain.lotto;

import lotto.interfaces.adapter.outbound.ErrorMessages;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BonusNumberTest {
    @ParameterizedTest
    @DisplayName("로또 범위를 초과했을 경우 예외")
    @ValueSource(ints = {-1, 0, 46})
    void 로또_범위를_초과할_경우_예외(int n) {
        assertThatThrownBy(() -> new BonusNumber(n))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.LOTTO_NUMBER_OUT_OF_RANGE.formatObject());
    }
}
