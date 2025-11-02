package lotto.domain;

import static lotto.domain.Rank.FIVE;
import static lotto.domain.Rank.FIVE_BONUS;
import static lotto.domain.Rank.FOUR;
import static lotto.domain.Rank.SIX;
import static lotto.domain.Rank.THREE;
import static lotto.domain.Rank.ZERO;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class RankTest {

    @Nested
    class 기능_테스트 {

        @Test
        void 매칭_개수와_보너스로_등수를_결정한다() {
            assertAll(
                    () -> assertThat(Rank.of(6, false)).isEqualTo(SIX),
                    () -> assertThat(Rank.of(5, true)).isEqualTo(FIVE_BONUS),
                    () -> assertThat(Rank.of(5, false)).isEqualTo(FIVE),
                    () -> assertThat(Rank.of(4, false)).isEqualTo(FOUR),
                    () -> assertThat(Rank.of(3, false)).isEqualTo(THREE),
                    () -> assertThat(Rank.of(2, false)).isEqualTo(ZERO)
            );
        }

        @Test
        void 등수별_상금을_올바르게_반환한다() {
            assertAll(
                    () -> assertThat(SIX.prize()).isEqualTo(2000000000),
                    () -> assertThat(FIVE_BONUS.prize()).isEqualTo(30000000),
                    () -> assertThat(FIVE.prize()).isEqualTo(1500000),
                    () -> assertThat(FOUR.prize()).isEqualTo(50000),
                    () -> assertThat(THREE.prize()).isEqualTo(5000),
                    () -> assertThat(ZERO.prize()).isEqualTo(0)
            );
        }
    }
}
