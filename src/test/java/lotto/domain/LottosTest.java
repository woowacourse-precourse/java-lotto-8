package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LottosTest {

    @Test
    @DisplayName("Lottos는 우승 결과를 평가해 Rank 카운트를 반환한다")
    void evaluate() {
        Lottos lottos = new Lottos(List.of(
                new Lotto(List.of(1,2,3,4,5,6)),
                new Lotto(List.of(1,2,3,4,5,7)),
                new Lotto(List.of(1,2,3,4,5,8)),
                new Lotto(List.of(1,2,3,4,10,11)),
                new Lotto(List.of(1,2,3,10,11,12))
        ));
        WinningNumbers winning = new WinningNumbers(List.of(1,2,3,4,5,6), 7);

        Result result = lottos.evaluate(winning);

        assertThat(result.getCount(Rank.FIRST)).isEqualTo(1);
        assertThat(result.getCount(Rank.SECOND)).isEqualTo(1);
        assertThat(result.getCount(Rank.THIRD)).isEqualTo(1);
        assertThat(result.getCount(Rank.FOURTH)).isEqualTo(1);
        assertThat(result.getCount(Rank.FIFTH)).isEqualTo(1);
    }
}