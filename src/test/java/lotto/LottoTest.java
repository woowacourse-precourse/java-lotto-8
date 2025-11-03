package lotto;

import lotto.domain.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {

    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> Lotto.from(List.of(1, 2, 3, 4, 5, 6, 7)))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> Lotto.from(List.of(1, 2, 3, 4, 5, 5)))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호 6개로 로또를 생성한다.")
    @Test
    void createLottoWithSixNumbers() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        Lotto lotto = Lotto.from(numbers);
        assertThat(lotto).isNotNull();
    }

    @DisplayName("로또 번호의 개수가 6개 미만이면 예외가 발생한다")
    @Test
    void throwExceptionWhenLottoNumbersLessThanSix() {
        // given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        // when & then
        assertThatThrownBy(() -> Lotto.from(numbers))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("[ERROR]");
    }

    @DisplayName("로또 번호의 개수가 6개가 넘어가면 예외가 발생한다")
    @Test
    void throwExceptionWhenLottoNumbersExceedSix() {
        // given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7);

        // when & then
        assertThatThrownBy(() -> Lotto.from(numbers))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("[ERROR]");
    }

    @DisplayName("로또 번호중 1보다 작은 숫자가 있으면 예외가 발생한다")
    @Test
    void throwExceptionWhenLottoNumberIsLessThanOne() {
        // given
        List<Integer> numbers = List.of(0, 1, 2, 3, 4, 5);

        // when & then
        assertThatThrownBy(() -> Lotto.from(numbers))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("[ERROR]");
    }

    @DisplayName("로또 번호중에 45보다 큰 숫자가 있으면 예외가 발생한다")
    @Test
    void throwExceptionWhenLottoNumberIsGreaterThanFortyFive() {
        // given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 46);

        // when & then
        assertThatThrownBy(() -> Lotto.from(numbers))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("[ERROR]");
    }

    @DisplayName("다른 로또와 일치하는 번호 개수를 센다")
    @Test
    void countMatchingNumbers() {
        // given
        Lotto lotto1 = Lotto.from(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto2 = Lotto.from(List.of(4, 5, 6, 7, 8, 9));

        // when
        int matchCount = lotto1.countMatchingNumbers(lotto2);

        // then
        assertThat(matchCount).isEqualTo(3);
    }

    @DisplayName("특정 번호를 포함하는지 확인한다")
    @Test
    void hasNumber() {
        // given
        Lotto lotto = Lotto.from(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThat(lotto.hasNumber(1)).isTrue();
        assertThat(lotto.hasNumber(7)).isFalse();
    }
}
