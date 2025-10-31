package lotto.util;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;


public class StringUtilsTest {

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"  ", "\t", "\n"})
    void null이거나_빈_문자열이면_true를_반환한다(String input) {
        // act
        boolean result = StringUtils.isBlank(input);

        // assert
        assertThat(result).isTrue();
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "딸기", "strawberry", ","})
    void 유효한_문자열이면_false를_반환한다(String input) {
        // act
        boolean result = StringUtils.isBlank(input);

        // assert
        assertThat(result).isFalse();
    }
}
