package lotto;

import lotto.Dto.Lotto;
import lotto.Dto.LottoResult;
import lotto.Dto.LottoTickets;
import lotto.Dto.Rank;
import lotto.LottoService.LottoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("LottoService 클래스 테스트")
class LottoServiceTest {

    private LottoService lottoService;

    @BeforeEach
    void setUp() {
        lottoService = new LottoService();
    }

    @Test
    @DisplayName("구입 금액에 해당하는 만큼 로또를 구매한다.")
    void purchaseLottosTest() {
        // given
        int price = 5000;

        // when
        LottoTickets lottoTickets = lottoService.purchaseLottos(price);

        // then
        assertThat(lottoTickets.size()).isEqualTo(5);
    }

    @Test
    @DisplayName("당첨 통계 및 수익률을 정확하게 계산한다.")
    void calculateResultTest() {
        // given
        LottoTickets myTickets = new LottoTickets(List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),    // 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),    // 2등
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),    // 3등
                new Lotto(List.of(1, 2, 3, 4, 8, 9)),    // 4등
                new Lotto(List.of(1, 2, 3, 8, 9, 10)),   // 5등
                new Lotto(List.of(10, 11, 12, 13, 14, 15)) // 꽝
        ));
        int[] winningNumbers = {1, 2, 3, 4, 5, 6};
        int bonusNumber = 7;

        // when
        LottoResult result = lottoService.calculateResult(myTickets, winningNumbers, bonusNumber);

        // then
        Map<Rank, Integer> rankStatistics = result.getRankStatistics();
        assertThat(rankStatistics.get(Rank.FIRST)).isEqualTo(1);
        assertThat(rankStatistics.get(Rank.SECOND)).isEqualTo(1);
        assertThat(rankStatistics.get(Rank.THIRD)).isEqualTo(1);
        assertThat(rankStatistics.get(Rank.FOURTH)).isEqualTo(1);
        assertThat(rankStatistics.get(Rank.FIFTH)).isEqualTo(1);
        assertThat(rankStatistics.get(Rank.NONE)).isEqualTo(1);

        long totalPrize = Rank.FIRST.getPrizeMoney() + Rank.SECOND.getPrizeMoney() + Rank.THIRD.getPrizeMoney()
                + Rank.FOURTH.getPrizeMoney() + Rank.FIFTH.getPrizeMoney();
        double expectedProfitRate = (double) totalPrize / 6000 * 100;
        expectedProfitRate = Math.round(expectedProfitRate * 10.0) / 10.0;

        assertThat(result.getProfitRate()).isEqualTo(expectedProfitRate);
    }
}