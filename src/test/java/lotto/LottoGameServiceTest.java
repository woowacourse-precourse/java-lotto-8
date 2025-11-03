package lotto;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import lotto.service.LottoGameService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.*;

class LottoGameServiceTest {

    @DisplayName("구입 금액에 비례해 로또가 발행된다(1장=1000원).")
    @Test
    void 구매_개수_계산() {
        var service = new LottoGameService();
        var tickets = service.buy(8000);
        assertThat(tickets).hasSize(8);
    }

    @DisplayName("결과 집계: 1~5등 각 1개씩 카운트되는 시나리오")
    @Test
    void 결과_집계_정상() {
        var service = new LottoGameService();
        var winning = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6));
        int bonus = 7;

        var tickets = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),   // 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),   // 2등(5 + 보너스)
                new Lotto(List.of(1, 2, 3, 4, 5, 45)),  // 3등(5)
                new Lotto(List.of(1, 2, 3, 4, 44, 45)), // 4등(4)
                new Lotto(List.of(1, 2, 3, 40, 41, 42)),// 5등(3)
                new Lotto(List.of(8, 9, 10, 11, 12, 13))// 낙첨
        );

        Map<Rank, Integer> stat = service.calculateResult(tickets, winning, bonus);

        assertThat(stat.get(Rank.FIRST)).isEqualTo(1);
        assertThat(stat.get(Rank.SECOND)).isEqualTo(1);
        assertThat(stat.get(Rank.THIRD)).isEqualTo(1);
        assertThat(stat.get(Rank.FOURTH)).isEqualTo(1);
        assertThat(stat.get(Rank.FIFTH)).isEqualTo(1);

        // 낙첨은 Map에 키가 없을 수 있으니 총합으로도 점검
        int counted = stat.values().stream().mapToInt(Integer::intValue).sum();
        assertThat(counted).isEqualTo(5);
    }
}
