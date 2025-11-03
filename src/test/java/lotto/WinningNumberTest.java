package lotto;

import java.util.List;
import java.util.Set;
import lotto.domain.Lotto;
import lotto.domain.WinningNumber;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class WinningNumberTest {
    @Test
    @DisplayName("로또와 당첨 번호의 일치 개수를 계산한다.")
    void 로또_당첨_번호_일치_개수를_계산한다() {
        WinningNumber winningNumbers = new WinningNumber(Set.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 9, 8));

        assertThat(winningNumbers.countSameNumbers(lotto)).isEqualTo(4);
    }

    @Test
    @DisplayName("로또 번호에 보너스 번호가 포함되는지 확인한다.")
    void 로또_번호에_보너스_번호_포함여부를_확인한다() {
        WinningNumber winningNumbers = new WinningNumber(Set.of(1, 2, 3, 4, 5, 6), 7);
        Lotto lottoOne = new Lotto(List.of(1, 2, 3, 4, 9, 8));
        Lotto lottoTwo = new Lotto(List.of(1, 2, 3, 4, 9, 7));

        assertThat(winningNumbers.isBonusNumberContains(lottoOne)).isFalse();
        assertThat(winningNumbers.isBonusNumberContains(lottoTwo)).isTrue();
    }
}
