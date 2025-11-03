package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.Stream;
import lotto.exception.ExceptionMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class LottoTest {

    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_번호의_개수가_6개_미만이면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ExceptionMessage.INVALID_LOTTO_SIZE.getMessage());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 46})
    void 로또_번호가_범위를_벗어나면_예외가_발생한다(int wrongNumber) {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, wrongNumber)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ExceptionMessage.NUMBER_OUT_OF_RANGE.getMessage());
    }

    @ParameterizedTest
    @CsvSource(value = {
            "1, TRUE",
            "7, FALSE"
    })
    void 로또에_특정_번호가_포함하는지_확인할_수_있다(int number, boolean expectedResult) {
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        // when
        boolean result = lotto.contains(number);
        // then
        assertThat(result).isEqualTo(expectedResult);
    }

    @ParameterizedTest
    @MethodSource("provideLottoNumbers")
    void 로또끼리_숫자가_몇개_일치하는지_비교할_수_있다(
            List<Integer> numbers,
            List<Integer> otherNumbers,
            int expectedMatchingCount
    ) {
        // given
        Lotto lotto = new Lotto(numbers);
        Lotto otherLotto = new Lotto(otherNumbers);
        // when
        int matchingCount = lotto.findMatchingCount(otherLotto);
        // then
        assertThat(matchingCount).isEqualTo(expectedMatchingCount);
    }

    private static Stream<Arguments> provideLottoNumbers() {
        return Stream.of(
                Arguments.of(List.of(1, 2, 3, 4, 5, 6), List.of(1, 2, 3, 4, 5, 6), 6),
                Arguments.of(List.of(1, 2, 3, 4, 5, 6), List.of(1, 2, 3, 8, 9, 11), 3),
                Arguments.of(List.of(1, 2, 3, 4, 5, 6), List.of(7, 8, 9, 10, 11, 12), 0)
        );
    }
}
