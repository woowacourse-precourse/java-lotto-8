package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import lotto.enums.LottoRank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("로또 추첨 결과 테스트")
class LottoResultTest {

    @Test
    @DisplayName("등수별 당첨 개수를 정확히 센다")
    void 등수별_당첨_개수를_정확히_센다() {
        // given
        List<LottoRank> ranks = List.of(
                LottoRank.FIFTH,
                LottoRank.FIFTH,
                LottoRank.FOURTH,
                LottoRank.NONE,
                LottoRank.NONE
        );

        // when
        LottoResult result = LottoResult.from(ranks);

        // then
        assertThat(result.getCountByRank(LottoRank.FIFTH)).isEqualTo(2);
        assertThat(result.getCountByRank(LottoRank.FOURTH)).isEqualTo(1);
        assertThat(result.getCountByRank(LottoRank.THIRD)).isEqualTo(0);
    }

    @Test
    @DisplayName("총 당첨 금액을 정확히 계산한다")
    void 총_당첨_금액을_정확히_계산한다() {
        // given
        List<LottoRank> ranks = List.of(
                LottoRank.FIFTH,  // 5,000원
                LottoRank.FOURTH  // 50,000원
        );

        // when
        LottoResult result = LottoResult.from(ranks);
        long totalPrize = result.calculateTotalPrize();

        // then
        assertThat(totalPrize).isEqualTo(55_000L);
    }

    @Test
    @DisplayName("당첨되지 않은 경우 총 당첨 금액은 0원이다")
    void 당첨되지_않은_경우_총_당첨_금액은_0원이다() {
        // given
        List<LottoRank> ranks = List.of(
                LottoRank.NONE,
                LottoRank.NONE,
                LottoRank.NONE
        );

        // when
        LottoResult result = LottoResult.from(ranks);
        long totalPrize = result.calculateTotalPrize();

        // then
        assertThat(totalPrize).isEqualTo(0L);
    }
}