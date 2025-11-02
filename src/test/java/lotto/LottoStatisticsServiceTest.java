package lotto;

import lotto.service.LottoStatisticsService;
import lotto.service.LottoStatisticsServiceImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoStatisticsServiceTest {

    @DisplayName("총 당첨금을 계산한다.")
    @Test
    void 총_당첨금을_계산한다() {
        Map<Rank, Integer> statistics = Map.of(
                Rank.FIFTH, 3,
                Rank.THIRD, 1
        );
        LottoStatisticsService service = new LottoStatisticsServiceImpl();

        int totalPrizeMoney = service.calculateTotalPrizeMoney(statistics);

        assertThat(totalPrizeMoney).isEqualTo(1_515_000);
    }

    @DisplayName("수익률을 계산한다.")
    @Test
    void 수익률을_계산한다() {
        Payment payment = new Payment(10000);
        Map<Rank, Integer> statistics = Map.of(Rank.FOURTH, 1);
        LottoStatisticsService service = new LottoStatisticsServiceImpl();

        double profitRate = service.calculateProfitRate(payment, statistics);

        assertThat(profitRate).isEqualTo(500.0);
    }

    @DisplayName("당첨 내역이 없으면 수익률은 0이다.")
    @Test
    void 당첨_내역이_없으면_수익률은_0이다() {
        Payment payment = new Payment(5000);
        Map<Rank, Integer> statistics = Map.of();
        LottoStatisticsService service = new LottoStatisticsServiceImpl();

        double profitRate = service.calculateProfitRate(payment, statistics);

        assertThat(profitRate).isEqualTo(0.0);
    }

    @DisplayName("수익률을 소수점 둘째 자리에서 반올림한다.")
    @Test
    void 수익률을_소수점_둘째_자리에서_반올림한다() {
        Payment payment = new Payment(8000);
        Map<Rank, Integer> statistics = Map.of(Rank.FIFTH, 1);
        LottoStatisticsService service = new LottoStatisticsServiceImpl();

        double profitRate = service.calculateProfitRate(payment, statistics);

        assertThat(profitRate).isEqualTo(62.5);
    }
}