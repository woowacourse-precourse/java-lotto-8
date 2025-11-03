package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class LottoResultTest {

    @Test
    void 당첨_통계_계산() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),  // 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),  // 2등
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),  // 3등
                new Lotto(List.of(1, 2, 3, 4, 9, 10))  // 4등
        );
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);

        LottoResult result = new LottoResult(lottos, winningNumbers);

        assertThat(result.getCountByRank(Rank.FIRST)).isEqualTo(1);
        assertThat(result.getCountByRank(Rank.SECOND)).isEqualTo(1);
        assertThat(result.getCountByRank(Rank.THIRD)).isEqualTo(1);
        assertThat(result.getCountByRank(Rank.FOURTH)).isEqualTo(1);
    }

    @Test
    void 수익률_계산() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 11, 12, 13))  // 3개 일치 - 5등
        );
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);

        LottoResult result = new LottoResult(lottos, winningNumbers);
        double profitRate = result.calculateProfitRate(8000);

        assertThat(profitRate).isEqualTo(62.5);
    }

    @Test
    void 낙첨만_있는_경우() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(11, 12, 13, 14, 15, 16))
        );
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);

        LottoResult result = new LottoResult(lottos, winningNumbers);

        assertThat(result.getCountByRank(Rank.NONE)).isEqualTo(1);
        assertThat(result.calculateProfitRate(1000)).isEqualTo(0.0);
    }
}