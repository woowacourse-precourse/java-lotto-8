package service;

import java.util.HashMap;
import lotto.LottoRank;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class LottoServiceTest {

    private final LottoService lottoService = new LottoService();

    @Test
    void getYield() {
        // given
        HashMap<LottoRank, Integer> results = new HashMap<>();
        for (LottoRank lottoRank : LottoRank.values()) {
            results.put(lottoRank, 0);
        }
        results.put(LottoRank.FIFTH, 1);
        int seedMoney1 = 8000;
        int seedMoney2 = 1000;

        // when
        float yield1 = lottoService.getYield(results, seedMoney1);
        float goal1 = 62.5F;
        float yield2 = lottoService.getYield(results, seedMoney2);
        float goal2 = 500.0F;

        // then
        Assertions.assertThat(yield1).isEqualTo(goal1);
        Assertions.assertThat(yield2).isEqualTo(goal2);
    }
}