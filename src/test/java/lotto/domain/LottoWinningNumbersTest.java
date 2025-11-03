package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoWinningNumbersTest {

    @DisplayName("당첨 번호와 보너스 번호로 당첨 번호를 생성한다")
    @Test
    void createWinningNumbers() {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        LottoWinningNumbers lottoWinningNumbers = LottoWinningNumbers.of(winningNumbers, bonusNumber);
        assertThat(lottoWinningNumbers).isNotNull();
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다")
    @Test
    void throwExceptionWhenBonusNumberDuplicates() {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 6;

        assertThatThrownBy(() -> LottoWinningNumbers.of(winningNumbers, bonusNumber))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("[ERROR]");
    }

    @DisplayName("당첨 번호가 6개가 아니면 예외가 발생한다")
    @Test
    void throwExceptionWhenWinningNumbersAreNotSix() {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5);
        int bonusNumber = 7;

        assertThatThrownBy(() -> LottoWinningNumbers.of(winningNumbers, bonusNumber))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("[ERROR]");
    }

    @DisplayName("구매한 로또와 일치하는 번호 개수를 센다")
    @Test
    void countMatchingNumbers() {
        LottoWinningNumbers winningNumbers = LottoWinningNumbers.of(List.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = Lotto.from(List.of(1, 2, 3, 8, 9, 10));

        int matchCount = winningNumbers.countMatchingNumbers(lotto);

        assertThat(matchCount).isEqualTo(3);
    }
}