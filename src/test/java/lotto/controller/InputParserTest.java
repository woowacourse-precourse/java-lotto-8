package lotto.controller;

import lotto.controller.InputParser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class InputParserTest {

    InputParser inputParser = new InputParser();
    @DisplayName("숫자가 아닌 값을 입력한 경우")
    @Test
    void notANumberTest() {
        assertThatThrownBy(() -> inputParser.parseNumberInput("abc"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void notANumberTestWinnerNumber() {
        assertThatThrownBy(() -> inputParser.parseWinnerNumber("a,b,c,d,e,f"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
