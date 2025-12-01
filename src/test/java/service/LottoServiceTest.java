package service;

import controller.InputHandler;
import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.junit.jupiter.api.Assertions.*;

class LottoServiceTest {

    @DisplayName("getLotto : 1-45 범위 내 올바르게 생성되는지 확인")
    @Test
    void getLottoTest() {
        // when
        List<Integer> lottoList = new LottoService().getLotto();
        // then
        assertThatCode(() -> new Lotto(lottoList))
                .doesNotThrowAnyException();
    }

    @DisplayName("publishLottos : Lotto 발행이 설정된 개수만큼 되는지 확인")
    @Test
    void publishLottosTest() {
        // when
        int publishCount = 8;

        // then
        assertThatCode(() -> new LottoService().publishLottos(publishCount))
                .doesNotThrowAnyException();
        assertThat(new LottoService().publishLottos(publishCount).size())
                .isEqualTo(8);
    }

    @DisplayName("verifyRank : 로또 당첨 확인")
    @Test
    void verifyRankTest() throws Exception{
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 7);
        int bonus = 6;

        // when
        Method method = LottoService.class.getDeclaredMethod("verifyRank", Lotto.class, List.class, int.class);
        method.setAccessible(true);
        Rank rank = (Rank) method.invoke(new LottoService(), lotto, winningNumbers, bonus);
        // then
        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @DisplayName("checkResults : 발행된 로또의 등수를 집계한다")
    @Test
    void checkResultsTest() {
        // given
        LottoService lottoService = new LottoService();
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto2 = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        Lotto lotto3 = new Lotto(List.of(10, 11, 12, 13, 14, 15));

        List<Lotto> lottos = List.of(lotto1, lotto2, lotto3);

        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonus = 7;

        // when
        Map<Rank, Long> result = lottoService.checkResults(lottos, winningNumbers, bonus);

        // then
        assertThat(result.get(Rank.FIRST)).isEqualTo(1);
        assertThat(result.get(Rank.SECOND)).isEqualTo(1);
        assertThat(result.get(Rank.FAIL)).isEqualTo(1);
        assertThat(result.size()).isEqualTo(3);
    }

    @DisplayName("getProfitRate : 수익률 계산 테스트")
    @Test
    void getProfitRateTest() {
        // given
        LottoService lottoService = new LottoService();

        Map<Rank, Long> results = new HashMap<>();
        results.put(Rank.FIRST, 1L);
        results.put(Rank.SECOND, 0L);
        results.put(Rank.THIRD, 0L);
        results.put(Rank.FOURTH, 0L);
        results.put(Rank.FIFTH, 0L);

        int totalPurchase = 14_000;

        // when
        double profitRate = lottoService.getProfitRate(results, totalPurchase);

        // then
        double expected = ((double) Rank.FIRST.getMoney() / totalPurchase) * 100;
        assertThat(profitRate).isEqualTo(expected);
    }

}