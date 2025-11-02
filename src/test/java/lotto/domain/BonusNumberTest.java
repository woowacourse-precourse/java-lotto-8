package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.exception.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class BonusNumberTest {

    @ParameterizedTest
    @ValueSource(ints = {0, 46})
    @DisplayName("보너스 숫자가 1~45 사이가 아니면 예외가 발생한다.")
    void throwExceptionWhenInputLessThan1OrMoreThan45(int bonusNumber) throws Exception{
        assertThatThrownBy(() -> new BonusNumber(bonusNumber))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ErrorMessage.INVALID_BONUS_NUMBER_RANGE.getMessage());
    }
}