package lotto.domain;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static lotto.domain.Rank.*;
import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertAll;

class ResultTest {

    @Nested
    class 기능_테스트 {

        @Test
        void 존재하지_않는_등수는_0으로_표기된다() {
            Result result = new Result(Map.of(SIX, 1, FIVE_BONUS, 2), 123456);

            Map<Rank, Integer> counts = result.counts();

            assertAll(
                    () -> assertThat(counts.size()).isEqualTo(Rank.values().length),
                    () -> assertThat(counts.get(SIX)).isEqualTo(1),
                    () -> assertThat(counts.get(FIVE_BONUS)).isEqualTo(2),
                    () -> assertThat(counts.get(FIVE)).isEqualTo(0),
                    () -> assertThat(counts.get(FOUR)).isEqualTo(0),
                    () -> assertThat(counts.get(THREE)).isEqualTo(0),
                    () -> assertThat(counts.get(ZERO)).isEqualTo(0)
            );
        }

        @Test
        void 총_상금을_정상적으로_반환한다() {
            Result result = new Result(Map.of(), 2031550000);

            assertThat(result.profitPercent(2031550000)).isEqualTo("100.0%");
        }
    }
}