package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.EnumMap;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoResultsTest {

    LottoResults results;

    @BeforeEach
    void setUp() {
        results = new LottoResults(
                List.of(LottoRank.FIRST, LottoRank.FIRST, LottoRank.SECOND, LottoRank.FOURTH, LottoRank.FIRST));
    }

    @DisplayName("등수별 당첨 횟수를 집계한다")
    @Test
    void 등수별_당첨_횟수를_집계한다() {
        // act
        EnumMap<LottoRank, Integer> countByRank = results.countByRank();

        // assert
        assertThat(countByRank.get(LottoRank.FIRST)).isEqualTo(3);
        assertThat(countByRank.get(LottoRank.SECOND)).isEqualTo(1);
        assertThat(countByRank.get(LottoRank.THIRD)).isEqualTo(0);
        assertThat(countByRank.get(LottoRank.FOURTH)).isEqualTo(1);
        assertThat(countByRank.get(LottoRank.FIFTH)).isEqualTo(0);
    }

    @DisplayName("총 상금액을 계산한다")
    @Test
    void 총_상금액을_계산한다() {
        // act
        long totalPrice = results.totalPrice();

        // assert
        assertThat(totalPrice).isEqualTo(6_030_050_000L);
    }
}









