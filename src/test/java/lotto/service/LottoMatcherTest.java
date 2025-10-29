package lotto.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.domain.Prize;
import lotto.domain.WinningNumber;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoMatcherTest {
    @Test
    @DisplayName("올바른 우승 개수를 센다.")
    void countCorrectWinningCount() throws Exception{
        // given
        LottoMatcher matcher = new LottoMatcher();

        Lottos lottos = new Lottos(List.of(
            new Lotto(List.of(1, 2, 3, 4, 5, 6)),      // 1등
            new Lotto(List.of(1, 2, 3, 4, 5, 7)),      // 2등
            new Lotto(List.of(1, 2, 3, 4, 5, 8)),      // 3등
            new Lotto(List.of(1, 2, 3, 4, 8, 9)),      // 4등
            new Lotto(List.of(1, 2, 3, 8, 9, 10))      // 5등
        ));

        WinningNumber winningNumbers = new WinningNumber(new Lotto(List.of(1, 2, 3, 4, 5, 6)), new BonusNumber(7));

        // when
        LottoResult result = matcher.match(lottos, winningNumbers);

        // then
        assertThat(result.getCount(Prize.FIRST)).isEqualTo(1);
        assertThat(result.getCount(Prize.SECOND)).isEqualTo(1);
        assertThat(result.getCount(Prize.THIRD)).isEqualTo(1);
        assertThat(result.getCount(Prize.FOURTH)).isEqualTo(1);
        assertThat(result.getCount(Prize.FIFTH)).isEqualTo(1);
    }
}