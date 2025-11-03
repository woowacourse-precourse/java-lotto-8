package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThatCode;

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

    // TODO: 추가 기능 구현에 따른 테스트 코드 작성
    @DisplayName("로또 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(ints = {0, 46})
    void validateRangeFail(int outOfRangeNumber) {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 0)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");

        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("유효한 로또 번호(6개, 중복X, 범위 내)인 경우 예외가 발생하지 않는다.")
    @Test
    void createLottoSuccess() {
        assertThatCode(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6)))
                .doesNotThrowAnyException();

        assertThatCode(() -> new Lotto(List.of(1, 45, 10, 20, 30, 40)))
                .doesNotThrowAnyException();
    }

    @DisplayName("두 로또의 일치하는 번호 개수를 정확히 반환한다.")
    @ParameterizedTest(name = "일치 개수 {1}개")
    @MethodSource("provideLottoAndExpectedMatchCount")
    void countMatchingNumbers(Lotto otherLotto, int expectedCount) {
        // given
        Lotto myLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when
        int matchCount = myLotto.countMatchingNumbers(otherLotto);

        // then
        assertThat(matchCount).isEqualTo(expectedCount);
    }

    static Stream<Arguments> provideLottoAndExpectedMatchCount() {
        return Stream.of(
                Arguments.of(new Lotto(List.of(10, 11, 12, 13, 14, 15)), 0),
                Arguments.of(new Lotto(List.of(1, 2, 3, 13, 14, 15)), 3),
                Arguments.of(new Lotto(List.of(1, 2, 3, 4, 5, 15)), 5),
                Arguments.of(new Lotto(List.of(1, 2, 3, 4, 5, 6)), 6)
        );
    }

    @DisplayName("로또 번호에 특정 번호가 포함되어 있는지 정확히 확인한다.")
    @Test
    void containsNumber() {
        // given
        Lotto myLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThat(myLotto.containsNumber(3)).isTrue();
        assertThat(myLotto.containsNumber(7)).isFalse();
        assertThat(myLotto.containsNumber(1)).isTrue();
        assertThat(myLotto.containsNumber(45)).isFalse();
    }

    @DisplayName("getNumbers()가 불변 리스트를 반환하고, 정렬된 상태를 유지한다.")
    @Test
    void getNumbersReturnsSortedAndUnmodifiableList() {
        // given
        Lotto lotto = new Lotto(List.of(6, 5, 4, 3, 2, 1));

        // when
        List<Integer> numbers = lotto.getNumbers();

        // then
        assertThat(numbers).containsExactly(6, 5, 4, 3, 2, 1);

        assertThatThrownBy(() -> numbers.add(7))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}