package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultsTest {

    @Test
    @DisplayName("3개 일치하는 경우 5등으로 집계된다")
    void test_count_fifth_rank() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6))
        );
        WinningLotto winningLotto = WinningLotto.parse("1,2,3,7,8,9", 10);
        LottoResults results = new LottoResults(lottos, winningLotto);

        assertThat(results.getRankCount(Rank.FIFTH)).isEqualTo(1);
    }

    @Test
    @DisplayName("4개 일치하는 경우 4등으로 집계된다")
    void test_count_fourth_rank() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6))
        );
        WinningLotto winningLotto = WinningLotto.parse("1,2,3,4,8,9", 10);
        LottoResults results = new LottoResults(lottos, winningLotto);

        assertThat(results.getRankCount(Rank.FOURTH)).isEqualTo(1);
    }

    @Test
    @DisplayName("5개 일치 + 보너스 번호 미일치하는 경우 3등으로 집계된다")
    void test_count_third_rank() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6))
        );
        WinningLotto winningLotto = WinningLotto.parse("1,2,3,4,5,10", 7);
        LottoResults results = new LottoResults(lottos, winningLotto);

        assertThat(results.getRankCount(Rank.THIRD)).isEqualTo(1);
    }

    @Test
    @DisplayName("5개 일치 + 보너스 번호 일치하는 경우 2등으로 집계된다")
    void test_count_second_rank() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6))
        );
        WinningLotto winningLotto = WinningLotto.parse("1,2,3,4,5,10", 6);
        LottoResults results = new LottoResults(lottos, winningLotto);

        assertThat(results.getRankCount(Rank.SECOND)).isEqualTo(1);
    }

    @Test
    @DisplayName("6개 일치하는 경우 1등으로 집계된다")
    void test_count_first_rank() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6))
        );
        WinningLotto winningLotto = WinningLotto.parse("1,2,3,4,5,6", 7);
        LottoResults results = new LottoResults(lottos, winningLotto);

        assertThat(results.getRankCount(Rank.FIRST)).isEqualTo(1);
    }

    @Test
    @DisplayName("여러 개의 로또를 올바르게 집계할 수 있다")
    void test_aggregate_multiple_lottos() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(1, 2, 3, 4, 5, 10)),
                new Lotto(List.of(1, 2, 3, 4, 5, 7))
        );
        WinningLotto winningLotto = WinningLotto.parse("1,2,3,4,5,10", 6);
        LottoResults results = new LottoResults(lottos, winningLotto);

        assertThat(results.getRankCount(Rank.FIRST)).isEqualTo(0);
        assertThat(results.getRankCount(Rank.SECOND)).isEqualTo(1);
        assertThat(results.getRankCount(Rank.THIRD)).isEqualTo(2);
    }

    @Test
    @DisplayName("총 상금을 계산할 수 있다")
    void test_calculate_total_prize() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6))
        );
        WinningLotto winningLotto = WinningLotto.parse("1,2,3,7,8,9", 10);
        LottoResults results = new LottoResults(lottos, winningLotto);

        assertThat(results.getTotalPrize()).isEqualTo(5000L);
    }

    @Test
    @DisplayName("수익률을 계산할 수 있다")
    void test_calculate_profit_rate() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(7, 8, 9, 10, 11, 12)),
                new Lotto(List.of(13, 14, 15, 16, 17, 18)),
                new Lotto(List.of(19, 20, 21, 22, 23, 24)),
                new Lotto(List.of(25, 26, 27, 28, 29, 30)),
                new Lotto(List.of(31, 32, 33, 34, 35, 36)),
                new Lotto(List.of(37, 38, 39, 40, 41, 42)),
                new Lotto(List.of(1, 2, 3, 7, 8, 9))
        );
        WinningLotto winningLotto = WinningLotto.parse("1,2,3,4,5,6", 7);
        LottoResults results = new LottoResults(lottos, winningLotto);

        assertThat(results.getProfitRate()).isEqualTo(62.5);
    }

    @Test
    @DisplayName("상금이 없을 때 수익률은 0이다")
    void test_profit_rate_no_prize() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6))
        );
        WinningLotto winningLotto = WinningLotto.parse("10,11,12,13,14,15", 20);
        LottoResults results = new LottoResults(lottos, winningLotto);

        assertThat(results.getProfitRate()).isEqualTo(0.0);
    }
}