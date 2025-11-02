package lotto.domain; // (패키지 경로는 실제 프로젝트에 맞게 수정하세요)

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoResultCalculatorTest {

    private LottoResultCalculator calculator;

    private Map<Rank, Integer> createEmptyResultsMap() {
        Map<Rank, Integer> results = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            results.put(rank, 0);
        }
        return results;
    }

    @BeforeEach
    void setUp() {
        calculator = new LottoResultCalculator();
    }

    @DisplayName("로또 목록과 당첨 번호를 비교하여 정확한 당첨 통계를 생성한다.")
    @Test
    void calculateResults_AllRanks() {
        // given
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        List<Lotto> userLottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),   // 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),   // 2등
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),   // 3등
                new Lotto(List.of(1, 2, 3, 4, 8, 9)),   // 4등
                new Lotto(List.of(1, 2, 3, 8, 9, 10)),  // 5등
                new Lotto(List.of(1, 2, 8, 9, 10, 11)), // 꽝 (2개)
                new Lotto(List.of(1, 8, 9, 10, 11, 12))  // 꽝 (1개)
        );

        // when
        Map<Rank, Integer> results = calculator.calculateResults(userLottos, winningLotto);

        // then
        assertThat(results.get(Rank.FIRST)).isEqualTo(1);
        assertThat(results.get(Rank.SECOND)).isEqualTo(1);
        assertThat(results.get(Rank.THIRD)).isEqualTo(1);
        assertThat(results.get(Rank.FOURTH)).isEqualTo(1);
        assertThat(results.get(Rank.FIFTH)).isEqualTo(1);
        assertThat(results.get(Rank.MISS)).isEqualTo(2); // 꽝 2개
    }

    @DisplayName("예시 수익률(62.5%)을 정확하게 계산한다.")
    @Test
    void calculateProfitRate_ExampleCase() {
        // given
        Map<Rank, Integer> results = createEmptyResultsMap();
        results.put(Rank.FIFTH, 1);
        int purchaseAmount = 8000;

        // when
        double profitRate = calculator.calculateProfitRate(results, purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(62.5);
    }
    
    @DisplayName("수익률 계산 시 소수점 둘째 자리에서 반올림한다.")
    @Test
    void calculateProfitRate_RoundingCase() {
        // given
        Map<Rank, Integer> results = createEmptyResultsMap();
        results.put(Rank.FIFTH, 1);
        int purchaseAmount = 3000;

        // when
        double profitRate = calculator.calculateProfitRate(results, purchaseAmount);

        // then
        assertThat(profitRate).isEqualTo(166.7);
    }
}