package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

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

    @DisplayName("로또 번호가 1보다 작으면 예외가 발생한다.")
    @Test
    void 로또_번호가_1보다_작으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(0, 1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("로또 번호가 45보다 크면 예외가 발생한다.")
    @Test
    void 로또_번호가_45보다_크면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("로또 번호가 오름차순으로 정렬된다.")
    @Test
    void 로또_번호가_오름차순으로_정렬된다() {
        Lotto lotto = new Lotto(List.of(45, 1, 30, 15, 20, 10));
        List<Integer> numbers = lotto.getNumbers();
        assertThat(numbers).containsExactly(1, 10, 15, 20, 30, 45);
    }

    @DisplayName("일치하는 번호의 개수를 올바르게 계산한다.")
    @Test
    void 일치하는_번호의_개수를_올바르게_계산한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        List<Integer> winningNumbers = List.of(1, 2, 3, 7, 8, 9);
        int matchingCount = lotto.countMatchingNumbers(winningNumbers);
        assertThat(matchingCount).isEqualTo(3);
    }

    @DisplayName("보너스 번호 포함 여부를 올바르게 확인한다.")
    @Test
    void 보너스_번호_포함_여부를_올바르게_확인한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        assertThat(lotto.containsBonusNumber(6)).isTrue();
        assertThat(lotto.containsBonusNumber(7)).isFalse();
    }

    @DisplayName("유효한 로또 번호로 객체를 생성할 수 있다.")
    @Test
    void 유효한_로또_번호로_객체를_생성할_수_있다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        assertThat(lotto.getNumbers()).hasSize(6);
    }
}
