package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("LottoRank 클래스")
class LottoRankTest {

    @Test
    @DisplayName("6개가 일치하면 FIRST를 반환한다")
    void givenAllMatchNumber() {
        // given
        //모두 일치하는 경우 보너스 값은 상관없다.
        // when
        LottoRank rank = LottoRank.valueOf(6, true);
        // then
        assertThat(rank).isEqualTo(LottoRank.FIRST);
    }

    @Test
    @DisplayName("5개가 일치하고 보너스번호가 있으면 SECOND를 반환한다")
    void givenFiveMatchNumber_whenReturnSecond() {
        // given
        // when
        LottoRank rank = LottoRank.valueOf(5, true);
        // then
        assertThat(rank).isEqualTo(LottoRank.SECOND);
    }

    @Test
    @DisplayName("5개가 일치하고 보너스번호가 없으면 THIRD를 반환한다")
    void givenFiveMatchNumber_whenReturnThird() {
        // given
        // when
        LottoRank rank = LottoRank.valueOf(5, false);
        // then
        assertThat(rank).isEqualTo(LottoRank.THIRD);
    }
}
