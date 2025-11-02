package lotto.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class LottosTest {

    @Test
    @DisplayName("당첨 결과 집계 - Rank별 개수 계산")
    void calculate_result() {
        Lottos lottos = new Lottos(List.of(
                new Lotto(List.of(1,2,3,4,5,6)), // SIX_MATCH
                new Lotto(List.of(1,2,3,4,5,7)), // FIVE_AND_BONUS_MATCH (5 + bonus)
                new Lotto(List.of(1,2,3,4,5,8)), // FIVE_MATCH
                new Lotto(List.of(1,2,3,4,9,10)), // FOUR_MATCH
                new Lotto(List.of(1,2,3,11,12,13)), // THREE_MATCH
                new Lotto(List.of(31,32,33,34,35,36)) // ZERO_MATCH
        ));

        WinningLotto winning = new WinningLotto(new Lotto(List.of(1,2,3,4,5,6)), 7);

        Map<Rank, Integer> result = lottos.calculateResult(winning);

        Assertions.assertThat(result.get(Rank.SIX_MATCH)).isEqualTo(1);
        Assertions.assertThat(result.get(Rank.FIVE_AND_BONUS_MATCH)).isEqualTo(1);
        Assertions.assertThat(result.get(Rank.FIVE_MATCH)).isEqualTo(1);
        Assertions.assertThat(result.get(Rank.FOUR_MATCH)).isEqualTo(1);
        Assertions.assertThat(result.get(Rank.THREE_MATCH)).isEqualTo(1);
        Assertions.assertThat(result.getOrDefault(Rank.ZERO_MATCH, 0)).isEqualTo(1);
    }

}