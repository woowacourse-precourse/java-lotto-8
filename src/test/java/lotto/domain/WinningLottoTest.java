package lotto.domain;

import lotto.domain.winning.WinningLotto;
import lotto.exception.ExceptionMessage;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class WinningLottoTest {
    private static final String ERROR_PREFIX = "[ERROR] ";

    @Test
    void 범위_예외_테스트() {
        //given
        String value = "0,45,1,2,3,4";

        //when & then
        assertThatThrownBy(() -> new WinningLotto(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ERROR_PREFIX + ExceptionMessage.WINNING_LOTTO_NUMBER_RANGE_EXCEEDED);
    }

    @Test
    void 공백_예외_테스트() {
        //given
        String value = "1,2,3,4 ,5,6";

        //when & then
        assertThatThrownBy(() -> new WinningLotto(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ERROR_PREFIX + ExceptionMessage.WINNING_LOTTO_CONTAINS_WHITE_SPACE);
    }


    @Test
    void 빈문자열_예외_테스트() {
        //given
        String value = "";

        //when & then
        assertThatThrownBy(() -> new WinningLotto(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ERROR_PREFIX + ExceptionMessage.WINNING_LOTTO_REQUIRED);
    }


    @Test
    void 문자혼합_예외_테스트() {
        //given
        String value = "2a,1,4,5,6,7";

        //when & then
        assertThatThrownBy(() -> new WinningLotto(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ERROR_PREFIX + ExceptionMessage.WINNING_LOTTO_NUMBER_IS_NOT_VALID);
    }

    @Test
    void 실수_예외_테스트() {
        //given
        String value = "1.2,1,4,5,6,7";

        //when & then
        assertThatThrownBy(() -> new WinningLotto(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ERROR_PREFIX + ExceptionMessage.WINNING_LOTTO_NUMBER_IS_NOT_VALID);
    }

    @Test
    void 중복_숫자_예외_테스트() {
        //given
        String value = "1,1,2,3,4,5";

        //when & then
        assertThatThrownBy(() -> new WinningLotto(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ERROR_PREFIX + ExceptionMessage.WINNING_LOTTO_NUMBER_IS_DUPLICATED);
    }

    @Test
    void 정상_테스트() {
        //given
        String value = "1,2,3,4,5,6";

        //when & then
        // when & then
        assertThatCode(() -> new WinningLotto(value))
                .doesNotThrowAnyException();
    }

    @Test
    void 정상_테스트2() {
        //given
        String value = "10,20,30,40,1,2";

        //when & then
        // when & then
        assertThatCode(() -> new WinningLotto(value))
                .doesNotThrowAnyException();
    }
}
