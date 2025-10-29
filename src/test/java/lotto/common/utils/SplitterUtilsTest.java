package lotto.common.utils;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.common.exception.LottoException;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class SplitterUtilsTest {

    @ValueSource(strings = {"1,2,3,4,5,6", "1, 2, 3, 4, 5, 6"})
    @ParameterizedTest(name = "입력: {0}")
    void 문자열을_콤마_기준으로_분리하고_숫자를_반환(final String input) {
        // when
        final List<Integer> numbers = SplitterUtils.splitByComma(input);

        // then
        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @ValueSource(strings = {"a", "a,b,c", "1,2,a"})
    @ParameterizedTest(name = "입력: {0}")
    void 예외_분리한_문자열이_숫자가_아닐_경우(final String input) {
        // when & then
        assertThatThrownBy(() -> SplitterUtils.splitByComma(input))
                .isInstanceOf(LottoException.class)
                .hasMessageContaining("숫자가 아닙니다.");
    }
}