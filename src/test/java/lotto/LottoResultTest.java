package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoResultTest {
    private LottoResult lottoResult;

    @BeforeEach
    void setUp() {
        lottoResult = new LottoResult();
    }

    @Test
    @DisplayName("당첨 등수를 추가하면 개수가 증가한다")
    void addRank_increaseCount() {
        lottoResult.addRank(LottoRank.FIFTH);
        lottoResult.addRank(LottoRank.FIFTH);

        assertThat(lottoResult.getCount(LottoRank.FIFTH)).isEqualTo(2);
    }

    @Test
    @DisplayName("NONE 등수는 집계되지 않는다")
    void addRank_none_notCounted() {
        lottoResult.addRank(LottoRank.NONE);

        assertThat(lottoResult.getCount(LottoRank.NONE)).isEqualTo(0);
    }

    @Test
    @DisplayName("총 당첨 금액을 계산한다")
    void calculateTotalPrizeMoney_returnsCorrectAmount() {
        lottoResult.addRank(LottoRank.FIFTH);
        lottoResult.addRank(LottoRank.FOURTH);

        long total = lottoResult.calculateTotalPrizeMoney();

        assertThat(total).isEqualTo(55_000);
    }

    @Test
    @DisplayName("수익률을 계산한다")
    void calculateProfitRate_returnsCorrectRate() {
        lottoResult.addRank(LottoRank.FIFTH);

        double rate = lottoResult.calculateProfitRate(8000);

        assertThat(rate).isEqualTo(62.5);
    }

    @Test
    @DisplayName("수익률은 소수점 둘째 자리에서 반올림한다")
    void calculateProfitRate_roundsCorrectly() {
        lottoResult.addRank(LottoRank.FIFTH);
        lottoResult.addRank(LottoRank.FIFTH);

        double rate = lottoResult.calculateProfitRate(9000);

        assertThat(rate).isEqualTo(111.1);
    }

    @Test
    @DisplayName("구매한 로또들과 당첨 번호를 비교하여 결과를 집계한다")
    void matchLottos_calculatesAllRanks() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(1, 2, 3, 7, 8, 9)),
                new Lotto(List.of(10, 11, 12, 13, 14, 15))
        );
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);

        lottoResult.matchLottos(lottos, winningNumbers);

        assertThat(lottoResult.getCount(LottoRank.FIRST)).isEqualTo(1);
        assertThat(lottoResult.getCount(LottoRank.FIFTH)).isEqualTo(1);
    }
}
