package lotto.domain;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class WinningNumberTest {
    @Test
    @DisplayName("당첨 번호의 개수가 6개가 넘어가면 예외가 발생한다")
    void 당첨_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new WinningNumber(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("당첨 번호의 개수가 6개 미만이면 예외가 발생한다")
    void 당첨_번호의_개수가_6개_미만이면_예외가_발생한다() {
        assertThatThrownBy(() -> new WinningNumber(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("당첨 번호에 중복된 숫자가 있으면 예외가 발생한다")
    void 당첨_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new WinningNumber(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -10, -100})
    @DisplayName("당첨 번호가 최소값(1)보다 작으면 예외가 발생한다")
    void 당첨_번호가_최소값보다_작으면_예외가_발생한다(int invalidNumber) {
        assertThatThrownBy(() -> new WinningNumber(List.of(invalidNumber, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(ints = {46, 47, 50, 100})
    @DisplayName("당첨 번호가 최대값(45)보다 크면 예외가 발생한다")
    void 당첨_번호가_최대값보다_크면_예외가_발생한다(int invalidNumber) {
        assertThatThrownBy(() -> new WinningNumber(List.of(1, 2, 3, 4, 5, invalidNumber)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("유효한 당첨 번호로 객체를 생성할 수 있다")
    void 유효한_당첨_번호로_객체를_생성할_수_있다() {
        // given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        // when
        WinningNumber winningNumber = new WinningNumber(numbers);

        // then
        assertThat(winningNumber.getNumbers()).containsExactlyElementsOf(numbers);
    }

    @Test
    @DisplayName("getNumbers로 반환된 리스트는 불변이어야 한다")
    void getNumbers로_반환된_리스트는_불변이어야_한다() {
        // given
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThatThrownBy(() -> winningNumber.getNumbers().add(7))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    @DisplayName("contains 메서드는 당첨 번호에 포함된 숫자에 대해 true를 반환한다")
    void contains_메서드는_당첨_번호에_포함된_숫자에_대해_true를_반환한다() {
        // given
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThat(winningNumber.contains(1)).isTrue();
        assertThat(winningNumber.contains(3)).isTrue();
        assertThat(winningNumber.contains(6)).isTrue();
    }

    @Test
    @DisplayName("contains 메서드는 당첨 번호에 포함되지 않은 숫자에 대해 false를 반환한다")
    void contains_메서드는_당첨_번호에_포함되지_않은_숫자에_대해_false를_반환한다() {
        // given
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThat(winningNumber.contains(7)).isFalse();
        assertThat(winningNumber.contains(10)).isFalse();
        assertThat(winningNumber.contains(45)).isFalse();
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 5, 6})
    @DisplayName("contains 메서드는 당첨 번호의 모든 숫자에 대해 true를 반환한다")
    void contains_메서드는_당첨_번호의_모든_숫자에_대해_true를_반환한다(int number) {
        // given
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThat(winningNumber.contains(number)).isTrue();
    }

    @ParameterizedTest
    @ValueSource(ints = {7, 8, 9, 10, 20, 45})
    @DisplayName("contains 메서드는 당첨 번호에 포함되지 않은 모든 숫자에 대해 false를 반환한다")
    void contains_메서드는_당첨_번호에_포함되지_않은_모든_숫자에_대해_false를_반환한다(int number) {
        // given
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThat(winningNumber.contains(number)).isFalse();
    }
}
