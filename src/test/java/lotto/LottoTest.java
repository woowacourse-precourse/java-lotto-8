package lotto;

import lotto.model.Lotto;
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

    @Test
    void 로또_번호가_6개_미만이면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_번호가_6개면_정상이다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThat(lotto.getNumbers()).hasSize(6);
    }

    @Test
    void 당첨_번호와_일치_개수_확인() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        List<Integer> winningNumbers = List.of(1, 2, 3, 7, 8, 9);

        int matchCount = lotto.countMatch(winningNumbers);

        assertThat(matchCount).isEqualTo(3);
    }

    @Test
    void 당첨_번호와_모두_일치() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);

        int matchCount = lotto.countMatch(winningNumbers);

        assertThat(matchCount).isEqualTo(6);
    }

    @Test
    void 당첨_번호와_하나도_일치하지_않음() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        List<Integer> winningNumbers = List.of(7, 8, 9, 10, 11, 12);

        int matchCount = lotto.countMatch(winningNumbers);

        assertThat(matchCount).isEqualTo(0);
    }

    @Test
    void 보너스_번호_포함_확인() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        boolean contains = lotto.containsBonusNumber(6);

        assertThat(contains).isTrue();
    }

    @Test
    void 보너스_번호_미포함_확인() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        boolean contains = lotto.containsBonusNumber(7);

        assertThat(contains).isFalse();
    }

    @Test
    void 로또_번호_오름차순_정렬() {
        Lotto lotto = new Lotto(List.of(6, 3, 1, 5, 2, 4));

        List<Integer> sortedNumbers = lotto.getNumbers();

        assertThat(sortedNumbers).containsExactly(1, 2, 3, 4, 5, 6);
    }
}
