package lotto.domain.lotto;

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

    @DisplayName("로또 번호 범위에 맞지 않는 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호_범위에_맞지_않는_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(0, -1, 55, 100, 47, 45)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("자신의 로또 번호와 외부에서 들어온 로또 번호의 매칭 개수를 반환한다.")
    @Test
    void 자신의_로또_번호와_외부에서_들어온_로또_번호의_매칭_개수를_반환한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto buylotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThat(lotto.matchNumberCount(buylotto)).isEqualTo(6);
    }

    @DisplayName("list에 저장된 로또 번호는 오름차순 정렬이 되어있다.")
    @Test
    void test() {
        Lotto lotto = new Lotto(List.of(45, 44, 20, 10, 5, 1));

        assertThat(lotto.getNumbers())
                .isSortedAccordingTo(Integer::compareTo)
                .containsExactly(1, 5, 10, 20, 44, 45);
    }
}
