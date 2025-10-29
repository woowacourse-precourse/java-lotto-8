package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.exception.ErrorCode;
import org.junit.jupiter.api.Test;

class LottoNumberTest {

    @Test
    void 범위_미만의_숫자는_예외가_발생한다() {
        int number = LottoNumber.MIN_NUMBER - 1;

        assertThatThrownBy(() -> new LottoNumber(number))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.INVALID_LOTTO_RANGE.getMessage());
    }

    @Test
    void 범위_초과의_숫자는_예외가_발생한다() {
        int number = LottoNumber.MAX_NUMBER + 1;

        assertThatThrownBy(() -> new LottoNumber(number))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.INVALID_LOTTO_RANGE.getMessage());
    }
}
