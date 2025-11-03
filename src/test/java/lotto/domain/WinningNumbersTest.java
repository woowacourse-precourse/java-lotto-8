package lotto.domain;

import lotto.domain.winning.BonusNumber;
import lotto.domain.winning.WinningLotto;
import lotto.domain.winning.WinningNumbers;
import lotto.exception.ExceptionMessage;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class WinningNumbersTest {
    private static final String ERROR_PREFIX = "[ERROR] ";

    @Test
    void 중복_예외_테스트() {
        // given
        WinningLotto winningLotto = new WinningLotto("1,2,3,4,5,6");
        BonusNumber bonusNumber = new BonusNumber("6");

        // when & then
        assertThatThrownBy(() -> new WinningNumbers(winningLotto, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ERROR_PREFIX + ExceptionMessage.WINNING_NUMBERS_IS_DUPLICATED);
    }

    @Test
    void 정상_테스트() {
        // given
        WinningLotto winningLotto = new WinningLotto("1,2,3,4,5,6");
        BonusNumber bonusNumber = new BonusNumber("7");

        // when & then
        assertThatCode(() -> new WinningNumbers(winningLotto, bonusNumber))
                .doesNotThrowAnyException();
    }
}
