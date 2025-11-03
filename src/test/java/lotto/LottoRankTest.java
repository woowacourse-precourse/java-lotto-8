package lotto;

import lotto.domain.LottoRank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LottoRankTest {
    @Test
    @DisplayName("당첨 번호 일치 개수 및 보너스 개수 일치에 따라 등수가 결정된다.")
    void 당첨_번호_개수와_보너스_번호_일치에_따른_등수가_결정된다() {
        assertThat(LottoRank.of(6, false)).isEqualTo(LottoRank.FIRST_RANK);
        assertThat(LottoRank.of(5, true)).isEqualTo(LottoRank.SECOND_RANK);
        assertThat(LottoRank.of(5, false)).isEqualTo(LottoRank.THIRD_RANK);
        assertThat(LottoRank.of(4, false)).isEqualTo(LottoRank.FOURTH_RANK);
        assertThat(LottoRank.of(3, false)).isEqualTo(LottoRank.FIFTH_RANK);
        assertThat(LottoRank.of(2, false)).isEqualTo(LottoRank.NOTHING);
    }

    @Test
    @DisplayName("출력은 정렬된 순서로 반환된다.")
    void 출력은_정렬된_순서로_반환된다() {
        LottoRank[] result = LottoRank.print();
        assertThat(result).containsExactly(
            LottoRank.FIFTH_RANK,
            LottoRank.FOURTH_RANK,
            LottoRank.THIRD_RANK,
            LottoRank.SECOND_RANK,
            LottoRank.FIRST_RANK
        );
    }
}
