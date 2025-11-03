package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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
    void 범위를_벗어난_숫자가_있으면_예외가_발생한다() {
        List<Integer> numbers = List.of(50, 1, 2, 3, 4, 5);
        assertThatThrownBy(() -> new Lotto(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @Test
    void 로또_번호는_자동으로_오름차순_정렬된다() {
        Lotto lotto = new Lotto(List.of(45, 1, 3, 2, 5, 4));
        assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 45);
    }

    @Test
    void contains는_포함된_숫자에_대해_true를_반환한다() {
        Lotto lotto = new Lotto(List.of(1, 10, 20, 30, 40, 45));

        assertThat(lotto.contains(1)).isTrue();
        assertThat(lotto.contains(45)).isTrue();
        assertThat(lotto.contains(20)).isTrue();
    }

    @Test
    void contains는_포함되지_않은_숫자에_대해_false를_반환한다() {
        Lotto lotto = new Lotto(List.of(1, 10, 20, 30, 40, 45));

        assertThat(lotto.contains(2)).isFalse();
        assertThat(lotto.contains(44)).isFalse();
    }

    @Test
    void countMatch는_겹치는_숫자_개수를_정확히_반환한다() {
        Lotto a = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto b = new Lotto(List.of(4, 5, 6, 10, 11, 12));

        assertThat(a.countMatch(b)).isEqualTo(3);
        assertThat(b.countMatch(a)).isEqualTo(3);
    }
}
