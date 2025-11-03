package lotto.domain;

import static lotto.domain.LottoRank.FIFTH;
import static lotto.domain.LottoRank.FIRST;
import static lotto.domain.LottoRank.FOURTH;
import static lotto.domain.LottoRank.SECOND;
import static lotto.domain.LottoRank.THIRD;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.EnumMap;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("로또 결과 관련 기능 테스트")
public class LottoResultsTest {

    LottoResults results;

    @BeforeEach
    void setUp() {
        results = new LottoResults(
                List.of(FIRST, FIRST, SECOND, FOURTH, FIRST));
    }

    @DisplayName("[성공] 등수별 당첨 횟수를 집계한다")
    @Test
    void 등수별_당첨_횟수를_집계한다() {
        // act
        EnumMap<LottoRank, Integer> countByRank = results.countByRank();

        // assert
        assertThat(countByRank)
                .containsEntry(FIRST, 3)
                .containsEntry(SECOND, 1)
                .containsEntry(FOURTH, 1)
                .doesNotContainKeys(THIRD, FIFTH);
    }

    @DisplayName("[성공] 총 상금액을 계산한다")
    @Test
    void 총_상금액을_계산한다() {
        // act
        long totalPrice = results.totalPrice();

        // assert
        assertThat(totalPrice).isEqualTo(6_030_050_000L);
    }
}









