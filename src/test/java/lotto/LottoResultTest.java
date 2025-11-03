package lotto;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LottoResultTest {
    @DisplayName("로또 당첨 결과 계산이 정확히 수행된다.")
    @Test
    void 당첨결과_계산_정상작동() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1,2,3,4,5,6)),
                new Lotto(List.of(1,2,3,4,5,7)),
                new Lotto(List.of(1,2,3,4,5,8)),
                new Lotto(List.of(1,2,3,4,8,9))
        );

        List<Integer> winning = List.of(1,2,3,4,5,6);
        int bonus = 7;

        LottoResult result = new LottoResult(lottos, winning, bonus);

        Map<LottoRank, Integer> statistics = result.getResultMap();

        assertThat(statistics.get(LottoRank.FIRST)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.SECOND)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.THIRD)).isEqualTo(1);
        assertThat(statistics.get(LottoRank.FOURTH)).isEqualTo(1);
    }

    @DisplayName("총 수익률이 정확히 계산된다.")
    @Test
    void 수익률_계산_정상작동() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1,2,3,4,5,6)),
                new Lotto(List.of(1,2,3,4,5,7)),
                new Lotto(List.of(1,2,3,4,5,8)),
                new Lotto(List.of(1,2,3,4,8,9))
        );

        List<Integer> winning = List.of(1,2,3,4,5,6);
        int bonus = 7;

        LottoResult result = new LottoResult(lottos, winning, bonus);
        result.calculateProfit(4000);

        int totalPrize = 2_000_000_000 + 30_000_000 + 1_500_000 + 50_000;

        double expectedProfitRate = ((double) totalPrize / 4000) * 100;
        double actualProfitRate = result.getProfitRate();

        assertThat(actualProfitRate).isEqualTo(expectedProfitRate);
    }
}
