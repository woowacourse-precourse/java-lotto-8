package lotto.util;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InputParserTest {

    @DisplayName("당첨번호 정상 입력시 숫자가 분할되어 리스트에 저장된다.")
    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5,6", "1, 2, 3, 4, 5, 6"})
    void 당첨번호_정상_입력시_숫자가_분할되어_리스트에_저장된다(String input) {

        List<Integer> integers = InputParser.winnerNumberParse(input);

        Assertions.assertThat(integers)
                .hasSize(6);
    }

}