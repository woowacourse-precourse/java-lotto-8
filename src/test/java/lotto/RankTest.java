package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import lotto.model.Rank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RankTest {

    @DisplayName("6개 일치 시 1등을 반환한다")
    @Test
    void 일치6개면_1등() {
        assertThat(Rank.of(6, false)).isEqualTo(Rank.FIRST);
    }

    @DisplayName("5개 + 보너스 일치 시 2등을 반환한다")
    @Test
    void 일치5개_보너스_일치_2등() {
        assertThat(Rank.of(5, true)).isEqualTo(Rank.SECOND);
    }

    @DisplayName("5개 일치 + 보너스 불일치 시 3등을 반환한다")
    @Test
    void 일치5개_보너스_불일치_3등() {
        assertThat(Rank.of(5, false)).isEqualTo(Rank.THIRD);
    }

    @DisplayName("4개 일치 시 4등을 반환한다")
    @Test
    void 일치4개면_4등() {
        assertThat(Rank.of(4, false)).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("3개 일치 시 5등을 반환한다")
    @Test
    void 일치3개면_5등() {
        assertThat(Rank.of(3, false)).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("3개 미만 일치 시 MISS를 반환한다")
    @Test
    void 일치3개미만이면_MISS() {
        assertThat(Rank.of(2, false)).isEqualTo(Rank.MISS);
        assertThat(Rank.of(0, false)).isEqualTo(Rank.MISS);
    }

    @DisplayName("각 등수별 상금이 올바르다")
    @Test
    void 등수별_상금_검증() {
        assertThat(Rank.FIRST.prize()).isEqualTo(2_000_000_000L);
        assertThat(Rank.SECOND.prize()).isEqualTo(30_000_000L);
        assertThat(Rank.THIRD.prize()).isEqualTo(1_500_000L);
        assertThat(Rank.FOURTH.prize()).isEqualTo(50_000L);
        assertThat(Rank.FIFTH.prize()).isEqualTo(5_000L);
        assertThat(Rank.MISS.prize()).isEqualTo(0L);
    }
}

