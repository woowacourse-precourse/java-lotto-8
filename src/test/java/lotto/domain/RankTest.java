package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RankTest {

    @DisplayName("일치 개수가 6개이면 1등을 반환한다")
    @Test
    void 일치_개수가_6개이면_1등을_반환한다() {
        Rank rank = Rank.from(6, false);
        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @DisplayName("일치 개수가 5개이고 보너스 번호가 일치하지 않으면 3등을 반환한다")
    @Test
    void 일치_개수가_5개이고_보너스번호가_일치하지_않으면_3등을_반환한다() {
        Rank rank = Rank.from(5, false);
        assertThat(rank).isEqualTo(Rank.THIRD);
    }

    @DisplayName("일치 개수가 5개이고 보너스 번호가 일치하면 2등을 반환한다")
    @Test
    void 일치_개수가_5개이고_보너스번호가_일치하면_2등을_반환한다() {
        Rank rank = Rank.from(5, true);
        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @DisplayName("일치 개수가 4개이면 4등을 반환한다")
    @Test
    void 일치_개수가_4개이면_4등을_반환한다() {
        Rank rank = Rank.from(4, false);
        assertThat(rank).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("일치 개수가 4개이고 보너스 번호가 일치해도 4등을 반환한다")
    @Test
    void 일치_개수가_4개이고_보너스_번호가_일치해도_4등을_반환한다() {
        Rank rank = Rank.from(4, true);
        assertThat(rank).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("일치 개수가 3개이면 5등을 반환한다")
    @Test
    void 일치_개수가_3개이면_5등을_반환한다() {
        Rank rank = Rank.from(3, false);
        assertThat(rank).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("일치 개수가 2개 이하면 NONE을 반환한다")
    @Test
    void 일치_개수가_2개_이하면_NONE을_반환한다() {
        Rank rank = Rank.from(2, false);
        assertThat(rank).isEqualTo(Rank.NONE);
    }

    @DisplayName("각 Rank는 해당 상금 금액을 가진다")
    @Test
    void 각_Rank는_해당_상금_금액을_가진다() {
        assertThat(Rank.FIRST.getPrize().getAmount()).isEqualTo(2_000_000_000L);
        assertThat(Rank.SECOND.getPrize().getAmount()).isEqualTo(30_000_000L);
        assertThat(Rank.THIRD.getPrize().getAmount()).isEqualTo(1_500_000L);
        assertThat(Rank.FOURTH.getPrize().getAmount()).isEqualTo(50_000L);
        assertThat(Rank.FIFTH.getPrize().getAmount()).isEqualTo(5_000L);
        assertThat(Rank.NONE.getPrize().getAmount()).isEqualTo(0L);
    }
}
