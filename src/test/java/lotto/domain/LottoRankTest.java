package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoRankTest {
    @DisplayName("6개 번호 일치 시 1등을 반환한다.")
    @Test
    void 번호_6개_일치_시_1등을_반환한다() {
        LottoRank actualRank = LottoRank.getRank(6, false);

        assertThat(actualRank).isEqualTo(LottoRank.FIRST);
    }

    @DisplayName("5개 번호 일치 및 보너스 번호 일치 시 2등을 반환한다.")
    @Test
    void 번호_5개_일치_및_보너스_번호_일치_시_2등을_반환한다() {
        LottoRank actualRank = LottoRank.getRank(5, true);

        assertThat(actualRank).isEqualTo(LottoRank.SECOND);
    }

    @DisplayName("5개 번호 일치 및 보너스 번호 불일치 시 3등을 반환한다.")
    @Test
    void 번호_5개_일치_및_보너스_번호_붗일치_시_3등을_반환한다() {
        LottoRank actualRank = LottoRank.getRank(5, false);

        assertThat(actualRank).isEqualTo(LottoRank.THIRD);
    }

    @DisplayName("4개 번호 일치 시 4등을 반환한다.")
    @Test
    void 번호_4개_일치_시_4등을_반환한다() {
        LottoRank actualRank = LottoRank.getRank(4, false);

        assertThat(actualRank).isEqualTo(LottoRank.FOURTH);
    }

    @DisplayName("3개 번호 일치 시 5등을 반환한다.")
    @Test
    void 번호_3개_일치_시_5등을_반환한다() {
        LottoRank actualRank = LottoRank.getRank(3, false);

        assertThat(actualRank).isEqualTo(LottoRank.FIFTH);
    }

    @DisplayName("2개 이하 번호 일치 시 꽝(NONE)을 반환한다.")
    @Test
    void 번호_2개_이하_일치_시_NONE을_반환한다() {
        LottoRank actualRank = LottoRank.getRank(2, false);

        assertThat(actualRank).isEqualTo(LottoRank.NONE);
    }

    @DisplayName("1등 상금이 올바른지 확인한다.")
    @Test
    void 상금액이_1등인지_확인한다() {
        int actualPrize = LottoRank.FIRST.getPrize();

        assertThat(actualPrize).isEqualTo(2000000000);
    }

    @DisplayName("2등 상금이 올바른지 확인한다.")
    @Test
    void 상금액이_2등인지_확인한다() {
        int actualPrize = LottoRank.SECOND.getPrize();

        assertThat(actualPrize).isEqualTo(30000000);
    }

    @DisplayName("3등 상금이 올바른지 확인한다.")
    @Test
    void 상금액이_3등인지_확인한다() {
        int actualPrize = LottoRank.THIRD.getPrize();

        assertThat(actualPrize).isEqualTo(1500000);
    }

    @DisplayName("4등 상금이 올바른지 확인한다.")
    @Test
    void 상금액이_4등인지_확인한다() {
        int actualPrize = LottoRank.FOURTH.getPrize();

        assertThat(actualPrize).isEqualTo(50000);
    }

    @DisplayName("5등 상금이 올바른지 확인한다.")
    @Test
    void 상금액이_5등인지_확인한다() {
        int actualPrize = LottoRank.FIFTH.getPrize();

        assertThat(actualPrize).isEqualTo(5000);
    }

    @DisplayName("꽝(NONE) 상금이 올바른지 확인한다.")
    @Test
    void 상금액이_NONE인지_확인한다() {
        int actualPrize = LottoRank.NONE.getPrize();

        assertThat(actualPrize).isEqualTo(0);
    }
}
