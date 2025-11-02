package lotto.model;


import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoMatchTest {

    Lotto lotto = new Lotto(List.of(1,2,3,4,5,6));
    LottoMatch winning = new LottoMatch(lotto,7);

    @Test
    void 로또_매칭_후_로또_매칭_결과를_반환한다() {

        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), // 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)), // 2등
                new Lotto(List.of(1, 2, 3, 7, 8, 9)), // 5등
                new Lotto(List.of(10, 11, 12, 13, 14, 15)) // 꽝
        );

        Map result = winning.getLottoResult(lottos);
        assertThat(result.get(LottoRank.FIRST)).isEqualTo(1);
        assertThat(result.get(LottoRank.SECOND)).isEqualTo(1);
        assertThat(result.get(LottoRank.FIFTH)).isEqualTo(1);
        assertThat(result.get(LottoRank.NONE)).isEqualTo(1);

    }

}