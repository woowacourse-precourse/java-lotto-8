package lotto.lottoRank;

import lotto.domain.rank.LottoRank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LottoRankTest {

    @Test
    @DisplayName("6개 일치 시 1등을 반환한다")
    void matchRank_First() {
        LottoRank rank = LottoRank.matchRank(6, false);
        assertThat(rank).isEqualTo(LottoRank.FIRST);
        assertThat(rank.getPrize()).isEqualTo(2_000_000_000);
    }

    @Test
    @DisplayName("5개 일치 + 보너스 일치 시 2등을 반환한다")
    void matchRank_Second() {
        LottoRank rank = LottoRank.matchRank(5, true);
        assertThat(rank).isEqualTo(LottoRank.SECOND);
        assertThat(rank.getPrize()).isEqualTo(30_000_000);
    }

    @Test
    @DisplayName("5개 일치만 할 경우 3등을 반환한다")
    void matchRank_Third() {
        LottoRank rank = LottoRank.matchRank(5, false);
        assertThat(rank).isEqualTo(LottoRank.THIRD);
        assertThat(rank.getPrize()).isEqualTo(1_500_000);
    }

    @Test
    @DisplayName("4개 일치 시 4등을 반환한다")
    void matchRank_Fourth() {
        LottoRank rank = LottoRank.matchRank(4, false);
        assertThat(rank).isEqualTo(LottoRank.FOURTH);
        assertThat(rank.getPrize()).isEqualTo(50_000);
    }

    @Test
    @DisplayName("3개 일치 시 5등을 반환한다")
    void matchRank_Fifth() {
        LottoRank rank = LottoRank.matchRank(3, false);
        assertThat(rank).isEqualTo(LottoRank.FIFTH);
        assertThat(rank.getPrize()).isEqualTo(5_000);
    }

    @Test
    @DisplayName("일치 개수가 2개 이하이거나 조건이 맞지 않으면 NONE을 반환한다")
    void matchRank_None() {
        assertThat(LottoRank.matchRank(2, false)).isEqualTo(LottoRank.NONE);
        assertThat(LottoRank.matchRank(0, false)).isEqualTo(LottoRank.NONE);
        assertThat(LottoRank.matchRank(4, true)).isEqualTo(LottoRank.NONE); // 존재하지 않는 조합
    }

    @Test
    @DisplayName("각 등수의 조건(matchCount, requireBonus, prize)이 올바르게 설정되어 있다")
    void rankValues_Verification() {
        assertThat(LottoRank.FIRST.matchCount()).isEqualTo(6);
        assertThat(LottoRank.SECOND.requireBonus()).isTrue();
        assertThat(LottoRank.THIRD.getPrize()).isEqualTo(1_500_000);
        assertThat(LottoRank.FOURTH.matchCount()).isEqualTo(4);
        assertThat(LottoRank.FIFTH.requireBonus()).isFalse();
    }
}
