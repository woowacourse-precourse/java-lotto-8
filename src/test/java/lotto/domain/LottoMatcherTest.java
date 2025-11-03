package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoMatcherTest {
    private final WinningNumbers winningNumbers = WinningNumbers.from(List.of(1, 2, 3, 4, 5, 6));
    private final BonusNumber bonusNumber = BonusNumber.from(7, winningNumbers);

    @DisplayName("6개 번호가 모두 일치하면 1등이다")
    @Test
    void matchFirstPlace() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        Rank rank = LottoMatcher.match(lotto, winningNumbers, bonusNumber);

        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @DisplayName("5개 번호 일치하고 보너스 번호가 있으면 2등이다")
    @Test
    void matchSecondPlace() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));

        Rank rank = LottoMatcher.match(lotto, winningNumbers, bonusNumber);

        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @DisplayName("5개 번호 일치하고 보너스 번호가 없으면 3등이다")
    @Test
    void matchThirdPlace() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));

        Rank rank = LottoMatcher.match(lotto, winningNumbers, bonusNumber);

        assertThat(rank).isEqualTo(Rank.THIRD);
    }

    @DisplayName("4개 번호 일치하면 4등이다")
    @Test
    void matchFourthPlace() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 8, 9));

        Rank rank = LottoMatcher.match(lotto, winningNumbers, bonusNumber);

        assertThat(rank).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("3개 번호 일치하면 5등이다")
    @Test
    void matchFifthPlace() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 8, 9, 10));

        Rank rank = LottoMatcher.match(lotto, winningNumbers, bonusNumber);

        assertThat(rank).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("3개 미만 일치하면 당첨되지 않는다")
    @Test
    void matchNone() {
        Lotto lotto = new Lotto(List.of(1, 2, 8, 9, 10, 11));

        Rank rank = LottoMatcher.match(lotto, winningNumbers, bonusNumber);

        assertThat(rank).isEqualTo(Rank.NONE);
    }

    @DisplayName("로또들과 당첨 번호를 비교하여 등수별 당첨 횟수를 집계한다")
    @Test
    void aggregateRankCounts() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 8, 9, 10)),
                new Lotto(List.of(1, 2, 3, 4, 8, 9)),
                new Lotto(List.of(1, 2, 3, 4, 5, 6))
        );
        Map<Rank, Integer> rankCounts = LottoMatcher.calculateResults(lottos, winningNumbers, bonusNumber);

        assertThat(LottoMatcher.countByRank(rankCounts, Rank.FIFTH)).isEqualTo(1);
        assertThat(LottoMatcher.countByRank(rankCounts, Rank.FOURTH)).isEqualTo(1);
        assertThat(LottoMatcher.countByRank(rankCounts, Rank.FIRST)).isEqualTo(1);
    }

    @DisplayName("등수별 당첨 횟수에 따라 총 상금을 계산한다")
    @Test
    void calculateTotalPrize() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 8, 9, 10)),
                new Lotto(List.of(1, 2, 3, 4, 8, 9))
        );
        Map<Rank, Integer> rankCounts = LottoMatcher.calculateResults(lottos, winningNumbers, bonusNumber);

        long expectedTotal = Rank.FIFTH.prize() + Rank.FOURTH.prize();
        assertThat(LottoMatcher.calculateTotalPrize(rankCounts)).isEqualTo(expectedTotal);
    }
}
