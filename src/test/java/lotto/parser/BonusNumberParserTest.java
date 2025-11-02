package lotto.parser;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

public class BonusNumberParserTest {
    @DisplayName("입력값이 비어 있거나 null 값이라면 예외가 발생한다.")
    @ParameterizedTest
    @NullAndEmptySource
    void 입력값이_비어_있거나_null_값이라면_예외가_발생한다(String input) {
        assertThatThrownBy(() -> BonusNumberParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("입력값이 정수가 아니라면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"abc", "^#$", "하나"})
    void 입력값이_정수가_아니라면_예외가_발생한다(String input) {
        assertThatThrownBy(() -> BonusNumberParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
