package lotto.parser;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import lotto.exception.LottoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputParserTest {

    @Test
    @DisplayName("6개 미만의 숫자가 존재하는 경우에 오류 발생")
    void parseNumbersFailSize() {

        //given
        String strNumList = "1,2,3,4,5";

        //when
        IllegalArgumentException e = assertThrows(
                IllegalArgumentException.class,
                () -> InputParser.parseNumbers(strNumList)
        );

        //then
        assertThat(e.getMessage()).isEqualTo(LottoException.LOTTO_NUMBER_SIZE);
    }


    @Test
    @DisplayName("1 ~ 45의 범위를 벗어나는 숫자를 입력하는 경우 예외 발생")
    void parseNumbersFailRange() {

        //given
        String strNumList = "1,2,3,4,5,46";

        //when
        IllegalArgumentException e = assertThrows(
                IllegalArgumentException.class,
                () -> InputParser.parseNumbers(strNumList)
        );

        //then
        assertThat(e.getMessage()).isEqualTo(LottoException.LOTTO_NUMBER_RANGE);
    }

    @Test
    @DisplayName("당첨 번호에 중복되는 숫자가 등장하는 경우 오류 발생")
    void parseNumbersFailDuplicate() {

        //given
        String strNumList = "1,2,3,4,5,5";

        //when
        IllegalArgumentException e = assertThrows(
                IllegalArgumentException.class,
                () -> InputParser.parseNumbers(strNumList)
        );

        //then
        assertThat(e.getMessage()).isEqualTo(LottoException.LOTTO_NUMBER_DUPLICATE);
    }

}

