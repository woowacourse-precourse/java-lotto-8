package lotto.util;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("문자열 유틸 기능 테스트")
public class StringUtilsTest {

    @DisplayName("[성공] null이거나 공백만 포함된 문자열이면 true를 반환한다")
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"  ", "\t", "\n"})
    void null이거나_빈_문자열이면_true를_반환한다(String input) {
        // act
        boolean result = StringUtils.isBlank(input);

        // assert
        assertThat(result).isTrue();
    }

    @DisplayName("[성공] 공백이 아닌 유효한 문자열이면 false를 반환한다")
    @ParameterizedTest
    @ValueSource(strings = {"0", "딸기", "strawberry", ","})
    void 유효한_문자열이면_false를_반환한다(String input) {
        // act
        boolean result = StringUtils.isBlank(input);

        // assert
        assertThat(result).isFalse();
    }
}
