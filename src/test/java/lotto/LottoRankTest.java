package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import lotto.domain.LottoRank;
import lotto.domain.PrizeMoney;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


class LottoRankTest {

    @Test
    @DisplayName("6개 일치하면 1등이다.")
    void first() {
        LottoRank rank = LottoRank.of(6, false);

        assertThat(rank).isEqualTo(LottoRank.FIRST);
        assertThat(rank.getPrizeMoney()).isEqualTo(new PrizeMoney(2_000_000_000L));
    }

    @Test
    @DisplayName("5개 일치 + 보너스 일치하면 2등이다.")
    void second() {
        LottoRank rank = LottoRank.of(5, true);

        assertThat(rank).isEqualTo(LottoRank.SECOND);
        assertThat(rank.getPrizeMoney()).isEqualTo(new PrizeMoney(30_000_000L));
    }

    @Test
    @DisplayName("5개 일치하면 3등이다.")
    void third() {
        LottoRank rank = LottoRank.of(5, false);

        assertThat(rank).isEqualTo(LottoRank.THIRD);
        assertThat(rank.getPrizeMoney()).isEqualTo(new PrizeMoney(1_500_000L));
    }

    @Test
    @DisplayName("4개 일치하면 4등이다.")
    void fourth() {
        LottoRank rank = LottoRank.of(4, false);

        assertThat(rank).isEqualTo(LottoRank.FOURTH);
        assertThat(rank.getPrizeMoney()).isEqualTo(new PrizeMoney(50_000L));
    }

    @Test
    @DisplayName("3개 일치하면 5등이다.")
    void fifth() {
        LottoRank rank = LottoRank.of(3, false);

        assertThat(rank).isEqualTo(LottoRank.FIFTH);
        assertThat(rank.getPrizeMoney()).isEqualTo(new PrizeMoney(5_000L));
    }

    @Test
    @DisplayName("2개 이하 일치하면 낙첨이다.")
    void none() {
        LottoRank rank = LottoRank.of(2, false);

        assertThat(rank).isEqualTo(LottoRank.NONE);
        assertThat(rank.getPrizeMoney()).isEqualTo(new PrizeMoney(0L));
    }

    @Test
    @DisplayName("당첨 여부를 확인한다.")
    void isWinning() {
        assertThat(LottoRank.FIRST.isWinning()).isTrue();
        assertThat(LottoRank.FIFTH.isWinning()).isTrue();
        assertThat(LottoRank.NONE.isWinning()).isFalse();
    }

    @Test
    @DisplayName("등수별로 상금을 곱한 값을 계산한다.")
    void calculatePrize() {
        PrizeMoney total = LottoRank.FOURTH.calculatePrize(3);
        assertThat(total).isEqualTo(new PrizeMoney(150_000L));
    }
}