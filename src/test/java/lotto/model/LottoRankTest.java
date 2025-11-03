package lotto.model;


import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoRankTest {
    @Test
    @DisplayName("보너스 번호가 맞으면 2등을, 아니면 3등을 리턴해야함")
    void findSecondRank() {
        LottoRank findSecondRank = LottoRank.findRank(5, true);
        Assertions.assertThat(findSecondRank).isEqualTo(LottoRank.SECOND);

        LottoRank findThirdRank = LottoRank.findRank(5, false);
        Assertions.assertThat(findThirdRank).isEqualTo(LottoRank.THIRD);
    }

    @Test
    @DisplayName("당첨번호와 매칭되는 번호가 3개 미만이면 MISS 를 리턴한다")
    void zeroTest() {
        LottoRank findRank = LottoRank.findRank(2, false);
        Assertions.assertThat(findRank).isEqualTo(LottoRank.MISS);
    }
}