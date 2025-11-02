package lotto.parser;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

public class WinnerNumbersParserTest {

    @DisplayName("입력값이 비어 있거나 null 값이라면 예외가 발생한다.")
    @ParameterizedTest
    @NullAndEmptySource
    void 입력값이_비어_있거나_null_값이라면_예외가_발생한다(String input) {
        assertThatThrownBy(() -> WinnerNumbersParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구분된 값이 정수가 아니라면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {
            "^,!,#,%,(,[",
            "a,b,c,d,f,d",
            "일,이,삼,사,오,육",
            "1,2,3,4,,6"
    })
    void 구분된_값이_정수가_아니라면_예외가_발생한다(String input) {
        assertThatThrownBy(() -> WinnerNumbersParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
