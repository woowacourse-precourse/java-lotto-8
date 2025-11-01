package lotto;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.*;
class LottoResultTest {
    @Test
    void 로또결과_집계_테스트() {
        // given
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;

        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), // 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)), // 2등
                new Lotto(List.of(1, 2, 3, 4, 5, 8))  // 3등
        );

        // when
        LottoResult result = new LottoResult(lottos, winningLotto, bonusNumber);
        Map<Rank, Integer> resultMap = result.getResult();

        // then
        assertThat(resultMap.get(Rank.FIRST)).isEqualTo(1);
        assertThat(resultMap.get(Rank.SECOND)).isEqualTo(1);
        assertThat(resultMap.get(Rank.THIRD)).isEqualTo(1);
    }

    @Test
    void 수익률_계산_테스트() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;

        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), // 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)), // 2등
                new Lotto(List.of(1, 2, 3, 4, 5, 8))  // 3등
        );

        LottoResult result = new LottoResult(lottos, winningLotto, bonusNumber);

        double rate = result.calculateEarningRate(3000); // 3000원어치

        // 상금 총합
        double expected = ((2_000_000_000 + 30_000_000 + 1_500_000) / 3000.0) * 100;

        // 반올림하기
        expected = Math.round(expected * 10.0) / 10.0;

        assertThat(rate).isEqualTo(expected);
    }
}