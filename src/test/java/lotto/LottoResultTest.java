package lotto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {

    private LottoResult result;
    private WinningNumbers winning;

    @BeforeEach
    void setUp() {
        result = new LottoResult();
        // 당첨 번호: 1, 2, 3, 4, 5, 6, 보너스: 7
        winning = new WinningNumbers("1,2,3,4,5,6", "7");
    }

    @DisplayName("3개 일치 (5등) 결과를 정확히 카운트한다.")
    @Test
    void checkFifthRank() {
        Lotto fifthLotto = new Lotto(List.of(1, 2, 3, 10, 11, 12)); // 3개 일치
        result.addResult(fifthLotto, winning);

        assertThat(result.getResults().get(Rank.FIFTH)).isEqualTo(1);
        assertThat(result.getResults().get(Rank.NONE)).isEqualTo(0);
    }

    @DisplayName("2등 (5개 일치 + 보너스) 결과를 정확히 카운트한다.")
    @Test
    void checkSecondRank() {
        Lotto secondLotto = new Lotto(List.of(1, 2, 3, 4, 5, 7)); // 5개 일치 + 보너스 7
        result.addResult(secondLotto, winning);

        assertThat(result.getResults().get(Rank.SECOND)).isEqualTo(1);
    }

    @DisplayName("1등 (6개 일치) 결과를 정확히 카운트한다.")
    @Test
    void checkFirstRank() {
        Lotto firstLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6)); // 6개 일치
        result.addResult(firstLotto, winning);

        assertThat(result.getResults().get(Rank.FIRST)).isEqualTo(1);
    }

    @DisplayName("총 상금 계산이 정확한지 확인한다.")
    @Test
    void checkTotalPrizeCalculation() {
        Lotto first = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto fifth = new Lotto(List.of(1, 2, 3, 10, 11, 12));

        result.addResult(first, winning);  // 2,000,000,000원
        result.addResult(fifth, winning); // 5,000원

        long expectedPrize = 2_000_000_000L + 5_000L;

        // 간접적으로 totalPrize 필드를 검증하기 위해 수익률을 통해 확인
        // 수익률 = (2000005000 / spentMoney) * 100

        // 20000원 (20개) 구매 시 상금: 2,000,005,000원
        double profitRate = result.getProfitRate(20000);
        // 2000005000 / 20000 * 100 = 10000025.0 -> 소수점 둘째 자리 반올림
        assertThat(profitRate).isEqualTo(10000025.0);
    }

    @DisplayName("수익률을 소수점 둘째 자리에서 반올림하여 첫째 자리까지 출력한다.")
    @Test
    void checkProfitRateRounding() {
        // 구입 금액: 8000원
        // 5등 1개 당첨 시: 5000원
        Lotto fifth = new Lotto(List.of(1, 2, 3, 10, 11, 12));
        result.addResult(fifth, winning);

        // 수익률 = (5000 / 8000) * 100 = 62.5%
        assertThat(result.getProfitRate(8000)).isEqualTo(62.5);
    }
}