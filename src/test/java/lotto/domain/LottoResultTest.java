package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.*;

class LottoResultTest {

    @DisplayName("로또 번호가 6개 일치하면 1등으로 계산된다")
    @Test
    void 로또_6개_일치_1등_검증() {
        List<Lotto> lottos = List.of(new Lotto(List.of(1, 2, 3, 4, 5, 6)));
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        LottoResult result = new LottoResult(lottos, winningNumbers, bonusNumber);

        assertThat(result.getRankCount().get(Rank.FIRST)).isEqualTo(1);
    }

    @DisplayName("로또 번호가 5개 일치하고 보너스 번호가 일치하면 2등으로 계산된다")
    @Test
    void 로또_5개_보너스_일치_2등_검증() {
        List<Lotto> lottos = List.of(new Lotto(List.of(1, 2, 3, 4, 5, 7)));
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        LottoResult result = new LottoResult(lottos, winningNumbers, bonusNumber);

        assertThat(result.getRankCount().get(Rank.SECOND)).isEqualTo(1);
    }

    @DisplayName("로또 번호가 5개 일치하고 보너스 번호가 다르면 3등으로 계산된다")
    @Test
    void 로또_5개_보너스_불일치_3등_검증() {
        List<Lotto> lottos = List.of(new Lotto(List.of(1, 2, 3, 4, 5, 8)));
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        LottoResult result = new LottoResult(lottos, winningNumbers, bonusNumber);

        assertThat(result.getRankCount().get(Rank.THIRD)).isEqualTo(1);
    }

    @DisplayName("로또 번호가 4개 일치하면 4등으로 계산된다")
    @Test
    void 로또_4개_일치_4등_검증() {
        List<Lotto> lottos = List.of(new Lotto(List.of(1, 2, 3, 4, 9, 10)));
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        LottoResult result = new LottoResult(lottos, winningNumbers, bonusNumber);

        assertThat(result.getRankCount().get(Rank.FOURTH)).isEqualTo(1);
    }

    @DisplayName("로또 번호가 3개 일치하면 5등으로 계산된다")
    @Test
    void 로또_3개_일치_5등_검증() {
        List<Lotto> lottos = List.of(new Lotto(List.of(1, 2, 3, 10, 11, 12)));
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        LottoResult result = new LottoResult(lottos, winningNumbers, bonusNumber);

        assertThat(result.getRankCount().get(Rank.FIFTH)).isEqualTo(1);
    }

    @DisplayName("로또 번호가 일치하지 않으면 미당첨(MISS)으로 계산된다")
    @Test
    void 로또_미당첨_검증() {
        List<Lotto> lottos = List.of(new Lotto(List.of(10, 11, 12, 13, 14, 15)));
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        LottoResult result = new LottoResult(lottos, winningNumbers, bonusNumber);

        assertThat(result.getRankCount().get(Rank.MISS)).isEqualTo(1);
    }

    @DisplayName("총 상금과 수익률을 정확히 계산한다")
    @Test
    void 수익률_계산_검증() {
        // 1등(2,000,000,000) 1개 + 5등(5,000) 1개 = 2,000,005,000원
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),  // 1등
                new Lotto(List.of(1, 2, 3, 10, 11, 12)) // 5등
        );
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        LottoResult result = new LottoResult(lottos, winningNumbers, bonusNumber);
        double profitRate = result.calculateProfitRate(2000); // 2,000원 사용

        // 총 상금 2,000,005,000 / 2,000 = 100,000,250.0%
        assertThat(profitRate).isEqualTo(100_000_250.0);
    }
}
