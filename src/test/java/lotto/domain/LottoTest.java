package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoTest {

    private Lotto lotto;
    private List<Integer> winningNumbers;

    @BeforeEach
    void setUp() {
        // given
        lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        winningNumbers = List.of(1, 3, 5, 7, 9, 11);
    }

    @DisplayName("로또_번호는_오름차순으로_정렬되어야_한다")
    @Test
    void 로또_번호는_오름차순으로_정렬되어야_한다() {
        // given
        Lotto unsorted = new Lotto(List.of(6, 1, 4, 2, 5, 3));

        // when
        List<Integer> sortedNumbers = unsorted.getNumbers();

        // then
        assertThat(sortedNumbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("로또가_특정_번호를_포함하는지_확인할_수_있다")
    @Test
    void 로또가_특정_번호를_포함하는지_확인할_수_있다() {
        // when & then
        assertThat(lotto.contains(3)).isTrue();
        assertThat(lotto.contains(10)).isFalse();
    }

    @DisplayName("로또와_당첨_번호의_일치_개수를_계산할_수_있다")
    @Test
    void 로또와_당첨_번호의_일치_개수를_계산할_수_있다() {
        // when
        int matched = lotto.countMatched(winningNumbers);

        // then
        assertThat(matched).isEqualTo(3);
    }

    @DisplayName("유효하지_않은_번호로_로또를_생성하면_예외가_발생한다")
    @Test
    void 유효하지_않은_번호로_로또를_생성하면_예외가_발생한다() {
        // given
        List<Integer> invalid = List.of(0, 2, 3, 4, 5, 6);

        // when & then
        assertThatThrownBy(() -> new Lotto(invalid))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
