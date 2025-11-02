package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

public class LottoResultTest {

    @Test
    void 당첨_통계를_계산() {
        AnswerLotto answerLotto = new AnswerLotto(new Lotto(List.of(1, 2, 3, 4, 5, 6)), 7);
        List<Lotto> userLottoList = List.of(
                new Lotto(List.of(1, 2, 3, 10, 11, 12)),
                new Lotto(List.of(1, 2, 3, 4, 11, 12)),
                new Lotto(List.of(10, 11, 12, 13, 14, 15))
        );

        LottoResult lottoResult = new LottoResult(userLottoList, answerLotto);
        Map<Rank, Integer> statistics = lottoResult.getStatistics();

        assertThat(statistics.get(Rank.FIFTH)).isEqualTo(1);
        assertThat(statistics.get(Rank.FOURTH)).isEqualTo(1);
        assertThat(statistics.get(Rank.MISS)).isEqualTo(1);
        assertThat(statistics.get(Rank.FIRST)).isEqualTo(0);
    }

    @Test
    void 총_수익률을_계산() {
        AnswerLotto answerLotto = new AnswerLotto(new Lotto(List.of(1, 2, 3, 4, 5, 6)), 7);
        List<Lotto> userLottoList = List.of(new Lotto(List.of(1, 2, 3, 10, 11, 12)));
        int purchaseAmount = 8000;
        LottoResult lottoResult = new LottoResult(userLottoList, answerLotto);

        double profitRate = lottoResult.calculateProfitRate(purchaseAmount);

        assertThat(profitRate).isEqualTo(62.5);
    }
}
