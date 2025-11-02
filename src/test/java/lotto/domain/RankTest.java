package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class RankTest {

    @DisplayName("6개 일치 시 1등을 반환한다.")
    @Test
    void shouldReturnFirstRank() {
        assertThat(Rank.valueOf(6, false)).isEqualTo(Rank.FIRST);
    }

    @DisplayName("5개 + 보너스 일치 시 2등을 반환한다.")
    @Test
    void shouldReturnSecondRank() {
        assertThat(Rank.valueOf(5, true)).isEqualTo(Rank.SECOND);
    }

    @DisplayName("5개 일치 시 3등을 반환한다.")
    @Test
    void shouldReturnThirdRank() {
        assertThat(Rank.valueOf(5, false)).isEqualTo(Rank.THIRD);
    }

    @DisplayName("4개 일치 시 4등을 반환한다.")
    @Test
    void shouldReturnFourthRank() {
        assertThat(Rank.valueOf(4, false)).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("3개 일치 시 5등을 반환한다.")
    @Test
    void shouldReturnFifthRank() {
        assertThat(Rank.valueOf(3, false)).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("2개 이하 일치 시 꽝(MISS)을 반환한다.")
    @Test
    void shouldReturnMissRank() {
        assertThat(Rank.valueOf(2, false)).isEqualTo(Rank.MISS);
        assertThat(Rank.valueOf(0, false)).isEqualTo(Rank.MISS);
    }

    @DisplayName("각 등수의 상금이 올바르게 설정되어 있다.")
    @Test
    void shouldHaveCorrectPrize() {
        assertThat(Rank.FIRST.getPrize()).isEqualTo(2_000_000_000);
        assertThat(Rank.SECOND.getPrize()).isEqualTo(30_000_000);
        assertThat(Rank.THIRD.getPrize()).isEqualTo(1_500_000);
        assertThat(Rank.FOURTH.getPrize()).isEqualTo(50_000);
        assertThat(Rank.FIFTH.getPrize()).isEqualTo(5_000);
    }
}
