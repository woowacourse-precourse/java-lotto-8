package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LottoRankTest {

    @Test
    @DisplayName("6개 일치 시 1등(FIRST)을 반환한다")
    void 로또번호가_6개_일치_시_1등을_반환한다() {
        // when
        LottoRank rank = LottoRank.of(6, false);

        // then
        assertThat(rank).isEqualTo(LottoRank.FIRST);
        assertThat(rank.getReward()).isEqualTo(2_000_000_000);
    }

    @Test
    @DisplayName("6개 일치 시 보너스 번호 일치 여부와 관계없이 1등(FIRST)을 반환한다")
    void 로또번호가_6개_일치_시_보너스_번호_일치_여부와_관계없이_1등을_반환한다() {
        // when
        LottoRank rankWithBonus = LottoRank.of(6, true);
        LottoRank rankWithoutBonus = LottoRank.of(6, false);

        // then
        assertThat(rankWithBonus).isEqualTo(LottoRank.FIRST);
        assertThat(rankWithoutBonus).isEqualTo(LottoRank.FIRST);
    }

    @Test
    @DisplayName("5개 일치하고 보너스 번호가 일치하면 2등(SECOND)을 반환한다")
    void 로또번호가_5개_일치하고_보너스_번호가_일치하면_2등을_반환한다() {
        // when
        LottoRank rank = LottoRank.of(5, true);

        // then
        assertThat(rank).isEqualTo(LottoRank.SECOND);
        assertThat(rank.getReward()).isEqualTo(30_000_000);
    }

    @Test
    @DisplayName("5개 일치하고 보너스 번호가 일치하지 않으면 3등(THIRD)을 반환한다")
    void 로또번호가_5개_일치하고_보너스_번호가_일치하지_않으면_3등을_반환한다() {
        // when
        LottoRank rank = LottoRank.of(5, false);

        // then
        assertThat(rank).isEqualTo(LottoRank.THIRD);
        assertThat(rank.getReward()).isEqualTo(1_500_000);
    }

    @Test
    @DisplayName("4개 일치 시 4등(FOURTH)을 반환한다")
    void 로또번호가_4개_일치_시_4등을_반환한다() {
        // when
        LottoRank rank = LottoRank.of(4, false);

        // then
        assertThat(rank).isEqualTo(LottoRank.FOURTH);
        assertThat(rank.getReward()).isEqualTo(50_000);
    }

    @Test
    @DisplayName("4개 일치 시 보너스 번호 일치 여부와 관계없이 4등(FOURTH)을 반환한다")
    void 로또번호가_4개_일치_시_보너스_번호_일치_여부와_관계없이_4등을_반환한다() {
        // when
        LottoRank rankWithBonus = LottoRank.of(4, true);
        LottoRank rankWithoutBonus = LottoRank.of(4, false);

        // then
        assertThat(rankWithBonus).isEqualTo(LottoRank.FOURTH);
        assertThat(rankWithoutBonus).isEqualTo(LottoRank.FOURTH);
    }

    @Test
    @DisplayName("3개 일치 시 5등(FIFTH)을 반환한다")
    void 로또번호가_3개_일치_시_5등을_반환한다() {
        // when
        LottoRank rank = LottoRank.of(3, false);

        // then
        assertThat(rank).isEqualTo(LottoRank.FIFTH);
        assertThat(rank.getReward()).isEqualTo(5_000);
    }

    @Test
    @DisplayName("3개 일치 시 보너스 번호 일치 여부와 관계없이 5등(FIFTH)을 반환한다")
    void 로또번호가_3개_일치_시_보너스_번호_일치_여부와_관계없이_5등을_반환한다() {
        // when
        LottoRank rankWithBonus = LottoRank.of(3, true);
        LottoRank rankWithoutBonus = LottoRank.of(3, false);

        // then
        assertThat(rankWithBonus).isEqualTo(LottoRank.FIFTH);
        assertThat(rankWithoutBonus).isEqualTo(LottoRank.FIFTH);
    }

    @ParameterizedTest
    @CsvSource({"0, false", "0, true", "1, false", "1, true", "2, false", "2, true"})
    @DisplayName("2개 이하 일치 시 당첨되지 않음(NONE)을 반환한다")
    void 로또번호가_2개_이하_일치_시_당첨되지_않음을_반환한다(int matchCount, boolean bonusMatch) {
        // when
        LottoRank rank = LottoRank.of(matchCount, bonusMatch);

        // then
        assertThat(rank).isEqualTo(LottoRank.NONE);
        assertThat(rank.getReward()).isEqualTo(0);
    }

    @Test
    @DisplayName("FIRST의 메시지를 올바르게 반환한다")
    void FIRST의_메시지를_올바르게_반환한다() {
        // when
        String message = LottoRank.FIRST.getMessage();

        // then
        assertThat(message).isEqualTo("6개 일치 (2,000,000,000원)");
    }

    @Test
    @DisplayName("SECOND의 메시지를 올바르게 반환한다")
    void SECOND의_메시지를_올바르게_반환한다() {
        // when
        String message = LottoRank.SECOND.getMessage();

        // then
        assertThat(message).isEqualTo("5개 일치, 보너스 볼 일치 (30,000,000원)");
    }

    @Test
    @DisplayName("THIRD의 메시지를 올바르게 반환한다")
    void THIRD의_메시지를_올바르게_반환한다() {
        // when
        String message = LottoRank.THIRD.getMessage();

        // then
        assertThat(message).isEqualTo("5개 일치 (1,500,000원)");
    }

    @Test
    @DisplayName("FOURTH의 메시지를 올바르게 반환한다")
    void FOURTH의_메시지를_올바르게_반환한다() {
        // when
        String message = LottoRank.FOURTH.getMessage();

        // then
        assertThat(message).isEqualTo("4개 일치 (50,000원)");
    }

    @Test
    @DisplayName("FIFTH의 메시지를 올바르게 반환한다")
    void FIFTH의_메시지를_올바르게_반환한다() {
        // when
        String message = LottoRank.FIFTH.getMessage();

        // then
        assertThat(message).isEqualTo("3개 일치 (5,000원)");
    }

    @Test
    @DisplayName("NONE의 메시지를 올바르게 반환한다")
    void NONE의_메시지를_올바르게_반환한다() {
        // when
        String message = LottoRank.NONE.getMessage();

        // then
        assertThat(message).isEqualTo("당첨되지 않음");
    }

    @Test
    @DisplayName("FIRST의 상금을 올바르게 반환한다")
    void FIRST의_상금을_올바르게_반환한다() {
        // when
        int reward = LottoRank.FIRST.getReward();

        // then
        assertThat(reward).isEqualTo(2_000_000_000);
    }

    @Test
    @DisplayName("SECOND의 상금을 올바르게 반환한다")
    void SECOND의_상금을_올바르게_반환한다() {
        // when
        int reward = LottoRank.SECOND.getReward();

        // then
        assertThat(reward).isEqualTo(30_000_000);
    }

    @Test
    @DisplayName("THIRD의 상금을 올바르게 반환한다")
    void THIRD의_상금을_올바르게_반환한다() {
        // when
        int reward = LottoRank.THIRD.getReward();

        // then
        assertThat(reward).isEqualTo(1_500_000);
    }

    @Test
    @DisplayName("FOURTH의 상금을 올바르게 반환한다")
    void FOURTH의_상금을_올바르게_반환한다() {
        // when
        int reward = LottoRank.FOURTH.getReward();

        // then
        assertThat(reward).isEqualTo(50_000);
    }

    @Test
    @DisplayName("FIFTH의 상금을 올바르게 반환한다")
    void FIFTH의_상금을_올바르게_반환한다() {
        // when
        int reward = LottoRank.FIFTH.getReward();

        // then
        assertThat(reward).isEqualTo(5_000);
    }

    @Test
    @DisplayName("NONE의 상금을 올바르게 반환한다")
    void NONE의_상금을_올바르게_반환한다() {
        // when
        int reward = LottoRank.NONE.getReward();

        // then
        assertThat(reward).isEqualTo(0);
    }

    @ParameterizedTest
    @CsvSource({
            "6, false, FIRST",
            "6, true, FIRST",
            "5, true, SECOND",
            "5, false, THIRD",
            "4, false, FOURTH",
            "4, true, FOURTH",
            "3, false, FIFTH",
            "3, true, FIFTH",
            "2, false, NONE",
            "1, false, NONE",
            "0, false, NONE"
    })
    @DisplayName("로또 번호 일치 개수와 보너스 번호 일치 여부에 따라 올바른 등수를 반환한다")
    void 로또번호_일치_개수와_보너스_번호_일치_여부에_따라_올바른_등수를_반환한다(
            int matchCount, boolean bonusMatch, LottoRank expectedRank) {
        // when
        LottoRank rank = LottoRank.of(matchCount, bonusMatch);

        // then
        assertThat(rank).isEqualTo(expectedRank);
    }

    @Test
    @DisplayName("모든 등수는 NONE을 제외하고 0보다 큰 상금을 가진다")
    void 모든_등수는_NONE을_제외하고_0보다_큰_상금을_가진다() {
        // when & then
        assertThat(LottoRank.FIRST.getReward()).isGreaterThan(0);
        assertThat(LottoRank.SECOND.getReward()).isGreaterThan(0);
        assertThat(LottoRank.THIRD.getReward()).isGreaterThan(0);
        assertThat(LottoRank.FOURTH.getReward()).isGreaterThan(0);
        assertThat(LottoRank.FIFTH.getReward()).isGreaterThan(0);
        assertThat(LottoRank.NONE.getReward()).isEqualTo(0);
    }

    @Test
    @DisplayName("상금은 등수가 높을수록 크다")
    void 상금은_등수가_높을수록_크다() {
        // when & then
        assertThat(LottoRank.FIRST.getReward())
                .isGreaterThan(LottoRank.SECOND.getReward());
        assertThat(LottoRank.SECOND.getReward())
                .isGreaterThan(LottoRank.THIRD.getReward());
        assertThat(LottoRank.THIRD.getReward())
                .isGreaterThan(LottoRank.FOURTH.getReward());
        assertThat(LottoRank.FOURTH.getReward())
                .isGreaterThan(LottoRank.FIFTH.getReward());
        assertThat(LottoRank.FIFTH.getReward())
                .isGreaterThan(LottoRank.NONE.getReward());
    }
}
