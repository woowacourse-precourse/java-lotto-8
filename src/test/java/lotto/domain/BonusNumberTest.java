package lotto.domain;

import lotto.domain.winning.BonusNumber;
import lotto.exception.ExceptionMessage;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class BonusNumberTest {
    private static final String ERROR_PREFIX = "[ERROR] ";

    @Test
    void 범위_예외_테스트() {
        //given
        String value = "46";

        //when & then
        assertThatThrownBy(() -> new BonusNumber(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ERROR_PREFIX + ExceptionMessage.BONUS_NUMBER_RANGE_EXCEEDED);
    }

    @Test
    void 공백_예외_테스트() {
        //given
        String value = "4 6";

        //when & then
        assertThatThrownBy(() -> new BonusNumber(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ERROR_PREFIX + ExceptionMessage.BONUS_NUMBER_CONTAINS_WHITE_SPACE);
    }


    @Test
    void 빈문자열_예외_테스트() {
        //given
        String value = "";

        //when & then
        assertThatThrownBy(() -> new BonusNumber(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ERROR_PREFIX + ExceptionMessage.BONUS_NUMBER_REQUIRED);
    }


    @Test
    void 문자혼합_예외_테스트() {
        //given
        String value = "2a";

        //when & then
        assertThatThrownBy(() -> new BonusNumber(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ERROR_PREFIX + ExceptionMessage.BONUS_NUMBER_IS_NOT_VALID);
    }
}
