package lotto.domain.result;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Rank 테스트: 당첨 규칙 및 당첨 결과 검증")
public class RankTest {

    @DisplayName("일치하는 번호 개수와 보너스 번호 일치 여부에 따라 등수와 상금 정보가 반환되어야 한다.")
    @ParameterizedTest
    @CsvSource(value = {
            "6, false, FIRST, 2000000000",   // 1등: 6개 일치
            "5, true, SECOND, 30000000",     // 2등: 5개 일치 + 보너스
            "5, false, THIRD, 1500000",      // 3등: 5개 일치
            "4, false, FOURTH, 50000",       // 4등: 4개 일치
            "3, false, FIFTH, 5000",         // 5등: 3개 일치
            "2, false, MISS, 0",             // 미당첨: 2개 일치 (최소 당첨 횟수 미만)
            "0, true, MISS, 0"               // 미당첨: 0개 일치 (보너스 일치 여부 무시)
    })
    void testGetRankByMatchCountAndBonus(
            int matchCount,
            boolean matchBonus,
            Rank expectedRank,
            long expectedPrize
    ) {
        Rank resultRank = Rank.valueOf(matchCount, matchBonus);
        assertThat(resultRank).isEqualTo(expectedRank);
        assertThat(resultRank.getPrize()).isEqualTo(expectedPrize);
    }
}
