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

    @DisplayName("로또 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @Test
    void 로또_번호의_범위가_벗어나면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.NUMBER_OUT_OF_RANGE.getMessage());
    }

    @DisplayName("Lotto 객체는 오름차순으로 정렬된 번호를 가진다.")
    @Test
    void 로또번호는_오름차순으로_정렬된다() {
        Lotto lotto = new Lotto(List.of(5, 2, 4, 1, 3, 6));

        List<Integer> numbers = lotto.getNumbers();

        assertThat(numbers).isSorted();
        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("당첨 로또와 일치하는 번호 개수를 반환한다.")
    @Test
    void 일치하는_번호_개수를_반환한다() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 7, 8, 9));
        Lotto lotto2 = new Lotto(List.of(10, 11, 12, 13, 14, 15));

        int matches1 = winningLotto.countMatches(lotto1);
        int matches2 = winningLotto.countMatches(lotto2);

        assertThat(matches1).isEqualTo(3);
        assertThat(matches2).isEqualTo(0);
    }
}
