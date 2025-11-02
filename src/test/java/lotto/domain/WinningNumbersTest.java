package lotto.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningNumbersTest {
    private static void assertWinningNumbersThrows(List<Integer> numbers, int bonus) {
        assertThatThrownBy(() -> createWinningNumbers(numbers, bonus))
                .isInstanceOf(IllegalArgumentException.class);
    }

    private static WinningNumbers createWinningNumbers(List<Integer> numbers, int bonus) {
        return new WinningNumbers(new LottoNumbers(numbers), new BonusNumber(bonus));
    }

    @Test
    void 당첨_번호의_개수가_6개가_아니면_예외가_발생한다() {
        assertWinningNumbersThrows(List.of(1, 2, 3, 4, 5), 6);
        assertWinningNumbersThrows(List.of(1, 2, 3, 4, 5, 6, 7), 8);
    }

    @Test
    void 당첨_번호가_1부터_45사이의_숫자가_아니면_예외가_발생한다() {
        assertWinningNumbersThrows(List.of(1, 2, 3, 4, 5, 55), 6);
        assertWinningNumbersThrows(List.of(0, 1, 2, 3, 4, 5), 6);
        assertWinningNumbersThrows(List.of(1, 2, 3, -4, 5, 6), 7);
    }

    @Test
    void 당첨_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertWinningNumbersThrows(List.of(1, 2, 3, 4, 5, 5), 6);
    }

    @Test
    void 보너스_번호가_1부터_45사이의_숫자가_아니면_예외가_발생한다() {
        assertWinningNumbersThrows(List.of(1, 2, 3, 4, 5, 6), -1);
        assertWinningNumbersThrows(List.of(1, 2, 3, 4, 5, 6), 0);
        assertWinningNumbersThrows(List.of(1, 2, 3, 4, 5, 6), 46);
    }

    @Test
    void 보너스_번호가_당첨_번호와_중복되면_예외가_발생한다() {
        assertWinningNumbersThrows(List.of(1, 2, 3, 4, 5, 6), 6);
    }

    @Test
    void 로또_번호를_당첨_번호와_비교하여_일치_개수를_반환한다() {
        WinningNumbers winningNumbers = createWinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = Lotto.from(List.of(1, 2, 3, 4, 5, 6));

        assertThat(winningNumbers.countMatches(lotto)).isEqualTo(6);
    }

    @Test
    void 로또_번호가_보너스_번호를_포함하면_true를_반환한다() {
        WinningNumbers winningNumbers = createWinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = Lotto.from(List.of(7, 8, 9, 10, 11, 12));

        assertThat(winningNumbers.isBonusMatched(lotto)).isTrue();
    }

    @Test
    void 로또_번호가_보너스_번호를_포함하지_않으면_false를_반환한다() {
        WinningNumbers winningNumbers = createWinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = Lotto.from(List.of(8, 9, 10, 11, 12, 13));

        assertThat(winningNumbers.isBonusMatched(lotto)).isFalse();
    }
}
