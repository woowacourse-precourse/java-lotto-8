package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.*;

class LottoServiceTest {

    private final LottoService lottoService = new LottoService();

    @Test
    @DisplayName("정상적으로 로또를 구매한다")
    void buyLottos_success() {
        int purchasePrice = 5000;
        List<Lotto> lottos = lottoService.buyLottos(purchasePrice);

        assertThat(lottos).hasSize(5);
        assertThat(lottos).allSatisfy(lotto ->
                assertThat(lotto.getNumbers()).hasSize(6)
        );
    }

    @Test
    @DisplayName("6개 모두 일치하면 1등")
    void firstPrize() {
        Lotto winner = new Lotto(List.of(1,2,3,4,5,6));
        Lotto lotto = new Lotto(List.of(1,2,3,4,5,6));
        Map<Rank, Integer> result = lottoService.getResult(
                List.of(lotto), winner, 7);

        assertThat(result.get(Rank.FIRST)).isEqualTo(1);
        assertThat(result.values().stream().mapToInt(Integer::intValue).sum()).isEqualTo(1);
    }

    @Test
    @DisplayName("5개 + 보너스 일치하면 2등, 5개만 일치하면 3등")
    void secondAndThirdPrize() {
        Lotto winner = new Lotto(List.of(1,2,3,4,5,6));
        Lotto lottoSecond = new Lotto(List.of(1,2,3,4,5,7)); // 5개 + 보너스
        Lotto lottoThird = new Lotto(List.of(1,2,3,4,5,8));  // 5개만 일치

        Map<Rank, Integer> result = lottoService.getResult(
                List.of(lottoSecond, lottoThird), winner, 7);

        assertThat(result.get(Rank.SECOND)).isEqualTo(1);
        assertThat(result.get(Rank.THIRD)).isEqualTo(1);
    }

    @Test
    @DisplayName("1000원 당 로또 1장만 발행됨")
    void buyLottos_oneTicketPer1000() {
        List<Lotto> lottos = lottoService.buyLottos(3000);
        assertThat(lottos).hasSize(3);
    }

    @Test
    @DisplayName("수익률 계산: 2등 1장, 5등 1장, 5000원 투입")
    void calculateYieldTest() {
        Map<Rank, Integer> results = Map.of(
                Rank.FIRST, 0,
                Rank.SECOND, 1,
                Rank.THIRD, 0,
                Rank.FOURTH, 0,
                Rank.FIFTH, 1
        );
        double yield = lottoService.calculateYield(results, 5000);
        assertThat(Math.round(yield)).isEqualTo(600100);
    }

    @Test
    @DisplayName("등수 없는 경우 모두 0")
    void allRanksZeroIfNoMatch() {
        Lotto winner = new Lotto(List.of(1,2,3,4,5,6));
        Lotto lotto = new Lotto(List.of(7,8,9,10,11,12));
        Map<Rank, Integer> result = lottoService.getResult(
                List.of(lotto), winner, 13);

        assertThat(result.values()).allMatch(res -> res == 0);
    }
}
