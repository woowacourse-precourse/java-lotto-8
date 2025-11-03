package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.EnumMap;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class WinningResultTest {

    @Test
    @DisplayName("유효한 당첨 결과로 정상 생성된다")
    void 유효한_당첨_결과로_정상_생성된다() {
        Map<Rank, Integer> ranks = new EnumMap<>(Rank.class);
        ranks.put(Rank.FIRST, 1);
        ranks.put(Rank.SECOND, 0);

        WinningResult winningResult = new WinningResult(ranks);

        assertThat(winningResult).isNotNull();
    }

    @Test
    @DisplayName("등수별 개수가 음수이면 예외가 발생한다")
    void 등수별_개수가_음수이면_예외가_발생한다() {
        Map<Rank, Integer> ranks = new EnumMap<>(Rank.class);
        ranks.put(Rank.FIRST, -1);

        assertThatThrownBy(() -> new WinningResult(ranks))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("등록되지 않은 등수는 0을 반환한다")
    void 등록되지_않은_등수는_0을_반환한다() {
        Map<Rank, Integer> ranks = new EnumMap<>(Rank.class);
        ranks.put(Rank.FIRST, 1);
        WinningResult winningResult = new WinningResult(ranks);

        int thirdCount = winningResult.getRankCount(Rank.THIRD);

        assertThat(thirdCount).isEqualTo(0);
    }

    @ParameterizedTest
    @MethodSource("rateOfReturnCases")
    @DisplayName("수익률을 계산한다")
    void 수익률을_계산한다(Map<Rank, Integer> ranks, int investment, double expectedRate) {
        WinningResult winningResult = new WinningResult(ranks);
        Money money = new Money(investment);

        double rateOfReturn = winningResult.calculateRateOfReturn(money);

        assertThat(rateOfReturn).isEqualTo(expectedRate);
    }

    static Stream<Arguments> rateOfReturnCases() {
        Map<Rank, Integer> case1 = new EnumMap<>(Rank.class);
        case1.put(Rank.FIFTH, 1);  // 5,000원

        Map<Rank, Integer> case2 = new EnumMap<>(Rank.class);
        case2.put(Rank.FIFTH, 3);  // 15,000원

        Map<Rank, Integer> case3 = new EnumMap<>(Rank.class);
        case3.put(Rank.NONE, 5);  // 0원

        Map<Rank, Integer> case4 = new EnumMap<>(Rank.class);
        case4.put(Rank.FIFTH, 1);   // 5,000원
        case4.put(Rank.FOURTH, 1);  // 50,000원
        case4.put(Rank.NONE, 3);    // 0원

        Map<Rank, Integer> case5 = new EnumMap<>(Rank.class);
        case5.put(Rank.FIRST, 1);  // 2,000,000,000원

        return Stream.of(
                Arguments.of(case1, 10000, 0.5),        // 당첨금 < 투자금
                Arguments.of(case2, 10000, 1.5),        // 당첨금 > 투자금
                Arguments.of(case3, 5000, 0.0),         // 당첨금 없음
                Arguments.of(case4, 5000, 11.0),        // 여러 등수 혼합
                Arguments.of(case5, 10000, 200_000.0)   // 1등 당첨
        );
    }

    @Test
    @DisplayName("빈 맵으로 생성하면 모든 등수가 0으로 초기화된다")
    void 빈_맵으로_생성하면_모든_등수가_0으로_초기화된다() {
        Map<Rank, Integer> ranks = new EnumMap<>(Rank.class);

        WinningResult winningResult = new WinningResult(ranks);

        assertThat(winningResult.getRankCount(Rank.FIRST)).isEqualTo(0);
        assertThat(winningResult.getRankCount(Rank.SECOND)).isEqualTo(0);
        assertThat(winningResult.getRankCount(Rank.THIRD)).isEqualTo(0);
        assertThat(winningResult.getRankCount(Rank.FOURTH)).isEqualTo(0);
        assertThat(winningResult.getRankCount(Rank.FIFTH)).isEqualTo(0);
        assertThat(winningResult.getRankCount(Rank.NONE)).isEqualTo(0);
    }
}
