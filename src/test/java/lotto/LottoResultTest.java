package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {

    private final Lotto winningLottoNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
    private final int bonusNumber = 7;
    private final NumDataLotto numDataLotto = new NumDataLotto(winningLottoNumbers, bonusNumber);

    @DisplayName("구매 로또 전체에 대한 당첨 통계를 정확하게 집계한다.")
    @Test
    void calculateResults_collectsCorrectCounts() {
        // 1. 2등 (5개 일치 + 보너스)
        Lotto secondRank = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        // 2. 5등 (3개 일치)
        Lotto fifthRank = new Lotto(List.of(1, 2, 3, 10, 11, 12));
        // 3. 꽝
        Lotto noneRank = new Lotto(List.of(10, 11, 12, 13, 14, 15));

        List<Lotto> purchasedLottos = List.of(secondRank, fifthRank, fifthRank, noneRank);
        long investedAmount = 4000; // 4장 구매

        LottoResult lottoResult = new LottoResult(purchasedLottos, numDataLotto, investedAmount);
        Map<Rank, Integer> results = lottoResult.getResults(); // <<< getResults() 사용

        assertThat(results.get(Rank.SECOND)).isEqualTo(1); // 2등 1개
        assertThat(results.get(Rank.FIFTH)).isEqualTo(2);  // 5등 2개
        assertThat(results.get(Rank.THIRD)).isEqualTo(0);  // 3등 0개 (예외 검증)
    }

    @DisplayName("총 상금 계산 및 수익률을 소수점 둘째 자리에서 반올림하여 정확히 계산한다.")
    @Test
    void calculateProfitRate_roundsCorrectly() {
        // 5등 1개 (5,000원) 당첨 시나리오 (실행 결과 예시)
        long investedAmount = 8000;

        // 5등 1개 당첨 로또를 생성 (3개 일치)
        Lotto purchasedLotto = new Lotto(List.of(1, 2, 3, 10, 11, 12));
        List<Lotto> purchasedLottos = List.of(purchasedLotto);

        LottoResult lottoResult = new LottoResult(purchasedLottos, numDataLotto, investedAmount);

        // 총 당첨 금액 확인 (5000원)
        assertThat(lottoResult.calculateTotalPrize()).isEqualTo(5000L); // <<< calculateTotalPrize() 사용

        // 수익률: (5000 / 8000) * 100 = 62.5%
        double profitRate = lottoResult.calculateProfitRate();
        assertThat(profitRate).isEqualTo(62.5);

        // 2. 반올림이 필요한 시나리오 (예: 51.55% -> 51.6%)
        // 이 테스트는 직접 상금을 조작하기 어려우므로, 실제 로직에 맞게 상금과 투자 금액을 설계해야 함

        // 5등 1개, 투자 금액 9700원으로 가정 -> 5000 / 9700 * 100 = 51.546... -> 51.5
        long investedAmount2 = 9700;
        LottoResult lottoResult2 = new LottoResult(purchasedLottos, numDataLotto, investedAmount2);
        assertThat(lottoResult2.calculateProfitRate()).isEqualTo(51.5);
    }
}