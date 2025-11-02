package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {

    @DisplayName("calculate 메서드는 Lotto 목록과 WinningLotto를 기반으로 rankCounts를 정확히 계산한다")
    @Test
    void calculate_메서드는_Lotto_목록과_WinningLotto를_기반으로_rankCounts를_정확히_계산한다() {
        WinningNumbers winningNumbers = WinningNumbers.of(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = WinningLotto.of(winningNumbers, 7);

        Lotto lotto1 = Lotto.of(List.of(1, 2, 3, 4, 5, 6)); // 1등
        Lotto lotto2 = Lotto.of(List.of(1, 2, 3, 4, 5, 7)); // 2등
        Lotto lotto3 = Lotto.of(List.of(1, 2, 3, 4, 5, 10)); // 3등
        Lotto lotto4 = Lotto.of(List.of(1, 2, 3, 4, 10, 11)); // 4등
        Lotto lotto5 = Lotto.of(List.of(1, 2, 3, 10, 11, 12)); // 5등
        Lotto lotto6 = Lotto.of(List.of(10, 11, 12, 13, 14, 15)); // 당첨 X

        List<Lotto> lottos = List.of(lotto1, lotto2, lotto3, lotto4, lotto5, lotto6);

        LottoResult result = LottoResult.calculate(lottos, winningLotto);

        Map<Rank, Integer> counts = result.getRankCounts();

        assertThat(counts.get(Rank.FIRST)).isEqualTo(1);
        assertThat(counts.get(Rank.SECOND)).isEqualTo(1);
        assertThat(counts.get(Rank.THIRD)).isEqualTo(1);
        assertThat(counts.get(Rank.FOURTH)).isEqualTo(1);
        assertThat(counts.get(Rank.FIFTH)).isEqualTo(1);
        assertThat(result.getTotalPurchaseAmount()).isEqualTo(6000);
    }

    @DisplayName("getTotalPrize 메서드는 rankCounts를 기반으로 총 당첨금을 계산한다")
    @Test
    void getTotalPrize_메서드는_rankCounts를_기반으로_총_당첨금을_계산한다() {
        WinningNumbers winningNumbers = WinningNumbers.of(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = WinningLotto.of(winningNumbers, 7);

        Lotto lotto1 = Lotto.of(List.of(1, 2, 3, 4, 5, 6)); // 1등
        Lotto lotto2 = Lotto.of(List.of(1, 2, 3, 4, 5, 7)); // 2등

        List<Lotto> lottos = List.of(lotto1, lotto2);

        LottoResult result = LottoResult.calculate(lottos, winningLotto);

        int expectedTotalPrize = Rank.FIRST.getPrize() + Rank.SECOND.getPrize();

        assertThat(result.getTotalPrize()).isEqualTo(expectedTotalPrize);
    }

    @DisplayName("getReturnRate 메서드는 총 당첨금과 총 구매금액을 기반으로 수익률을 계산한다")
    @Test
    void getReturnRate_메서드는_총_당첨금과_총_구매금액을_기반으로_수익률을_계산한다() {
        WinningNumbers winningNumbers = WinningNumbers.of(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = WinningLotto.of(winningNumbers, 7);

        Lotto lotto1 = Lotto.of(List.of(1, 2, 3, 4, 5, 6)); // 1등
        Lotto lotto2 = Lotto.of(List.of(1, 2, 3, 4, 5, 7)); // 2등

        List<Lotto> lottos = List.of(lotto1, lotto2);

        LottoResult result = LottoResult.calculate(lottos, winningLotto);

        double expectedReturnRate = (double) result.getTotalPrize() / result.getTotalPurchaseAmount() * 100;

        assertThat(result.getReturnRate()).isEqualTo(expectedReturnRate);
    }

    @DisplayName("calculate 메서드는 모든 Lotto가 당첨되지 않은 경우에도 rankCounts를 초기화한다")
    @Test
    void calculate_메서드는_모든_Lotto가_당첨되지_않은_경우에도_rankCounts를_초기화한다() {
        WinningNumbers winningNumbers = WinningNumbers.of(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = WinningLotto.of(winningNumbers, 7);

        List<Lotto> lottos = IntStream.range(0, 5)
                .mapToObj(i -> Lotto.of(List.of(10, 11, 12, 13, 14, 15)))
                .toList();

        LottoResult result = LottoResult.calculate(lottos, winningLotto);

        Map<Rank, Integer> counts = result.getRankCounts();

        assertThat(counts.values()).allMatch(count -> count == 0);
        assertThat(result.getTotalPurchaseAmount()).isEqualTo(5000);
    }
}
