package lotto.domain;

import lotto.domain.model.LottoResult;
import lotto.domain.model.RankCount;
import lotto.domain.model.RankRule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class LottoResultTest {

    @Nested
    @DisplayName("LottoResult 계산 로직 테스트")
    class LottoResultCalculationTest {

        private long ticketCount;
        private List<RankCount> rankCounts;

        @BeforeEach
        void setUp() {
            // 기본 테스트용 데이터 초기화
            this.ticketCount = 8;
            this.rankCounts = List.of(
                    new RankCount(RankRule.FIFTH, 1) // 1개 당첨 (5,000원)
            );
        }

        @Test
        @DisplayName("소수점이 한 자리일 경우 소수점 한 자리수만 계산된다 (62.5%)")
        void 수익률_소수점_한자리() {

            LottoResult result = new LottoResult(rankCounts, ticketCount);


            assertThat(result.getProfitRate()).isEqualTo("62.5");
        }

        @Test
        @DisplayName("소수점이 없는 경우에도 맨 뒤에 .0이 계산된다 (625.0)")
        void 수익률_소수점_없음() {

            RankRule customRule = RankRule.FOURTH;
            List<RankCount> adjustedRankCounts = List.of(
                    new RankCount(customRule, 1)
            );


            LottoResult result = new LottoResult(adjustedRankCounts, ticketCount);

            assertThat(result.getProfitRate()).isEqualTo("625.0");
        }

        @Test
        @DisplayName("소수점이 둘째 자리일 경우 반올림해서 계산된다 (55.56%)")
        void 수익률_소수점_둘째자리() {

            ticketCount = 9;
            LottoResult result = new LottoResult(rankCounts, ticketCount);


            assertThat(result.getProfitRate()).isEqualTo("55.56");
        }


    }
}
