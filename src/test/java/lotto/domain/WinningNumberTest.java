package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.exception.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WinningNumberTest {

    @Test
    @DisplayName("보너스 숫자가 우승 숫자와 중복시 에러가 발생한다.")
    void throwExceptionWhenBonusNumberIsDuplicatedWinningNumber() throws Exception{
        assertThatThrownBy(
            () -> new WinningNumber(new Lotto(List.of(1, 2, 3, 4, 5, 6)), new BonusNumber(6)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ErrorMessage.BONUS_NUMBER_DUPLICATED_WINNING_NUMBER.getMessage());
    }

}