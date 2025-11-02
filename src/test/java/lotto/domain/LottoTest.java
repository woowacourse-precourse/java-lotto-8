package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.Stream;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class LottoTest {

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

    @DisplayName("로또 번호가 6개가 아닌 경우 예외를 발생시킨다.")
    @ParameterizedTest
    @MethodSource("provideLottoLengthNotSixCase")
    void validate_lottoLengthMustSix(List<Integer> input) {
        Assertions.assertThatThrownBy(() -> new Lotto(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호가 1~45가 아닌 걍우 예외를 발생시킨다.")
    @ParameterizedTest
    @MethodSource("provideLottoOverBoundaryCase")
    void validate_lottoInBoundary(List<Integer> input) {
        Assertions.assertThatThrownBy(() -> new Lotto(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("입력된 로또 번호는 오름차순으로 정렬되어야 한다.")
    @ParameterizedTest
    @MethodSource("provideLottoSortCase")
    void sort_numbers(List<Integer> input, List<Integer> expected) {
        Lotto lotto = new Lotto(input);
        List<Integer> actual = lotto.getnumbers();

        Assertions.assertThat(actual).isEqualTo(expected);
    }

    private static Stream<Arguments> provideLottoLengthNotSixCase() {
        return Stream.of(
                Arguments.of(List.of(1, 2, 3, 4, 5)),
                Arguments.of(List.of(45)),
                Arguments.of(List.of(5, 8, 13, 25))
        );
    }

    private static Stream<Arguments> provideLottoOverBoundaryCase() {
        return Stream.of(
                Arguments.of(List.of(0, 2, 3, 4, 5, 6)),
                Arguments.of(List.of(3, 12, 24, 35, 45, 48)),
                Arguments.of(List.of(1, 45, 43, 23, 36, 0))
        );
    }

    private static Stream<Arguments> provideLottoSortCase() {
        return Stream.of(
                Arguments.of(List.of(9, 7, 4, 34, 12, 45), List.of(4, 7, 9, 12, 34, 45)),
                Arguments.of(List.of(9, 8, 7, 6, 5, 4), List.of(4, 5, 6, 7, 8, 9)),
                Arguments.of(List.of(2, 4, 6, 8, 10, 12), List.of(2, 4, 6, 8, 10, 12))
        );
    }

}
