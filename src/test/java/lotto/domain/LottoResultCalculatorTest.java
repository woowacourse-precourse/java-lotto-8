package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class LottoResultCalculatorTest {

    private final LottoResultCalculator calculator = new LottoResultCalculator();

    @DisplayName("6개 번호가 모두 일치하면 1등으로 분류된다.")
    @Test
    void 모든번호_일치하면_1등() {
        Lottos lottos = new Lottos(List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6))
        ));
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        int bonus = 7;

        Map<LottoRank, Integer> result = calculator.calculateResults(lottos, winning, bonus);

        assertThat(result.get(LottoRank.FIRST)).isEqualTo(1);
    }

    @DisplayName("5개 번호와 보너스 번호가 일치하면 2등으로 분류된다.")
    @Test
    void 다섯개번호_보너스일치하면_2등() {
        Lottos lottos = new Lottos(List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 7)) // bonus 7 포함
        ));
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        int bonus = 7;

        Map<LottoRank, Integer> result = calculator.calculateResults(lottos, winning, bonus);

        assertThat(result.get(LottoRank.SECOND)).isEqualTo(1);
    }

    @DisplayName("5개 번호만 일치하면 3등으로 분류된다.")
    @Test
    void 다섯개번호만_일치하면_3등() {
        Lottos lottos = new Lottos(List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 10)) // bonus 없음
        ));
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        int bonus = 7;

        Map<LottoRank, Integer> result = calculator.calculateResults(lottos, winning, bonus);

        assertThat(result.get(LottoRank.THIRD)).isEqualTo(1);
    }

    @DisplayName("4개 일치하면 4등, 3개 일치하면 5등으로 분류된다.")
    @Test
    void 네개세개_일치_검증() {
        Lottos lottos = new Lottos(List.of(
                new Lotto(List.of(1, 2, 3, 4, 40, 41)), // 4개
                new Lotto(List.of(1, 2, 3, 42, 43, 44))  // 3개
        ));
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        int bonus = 7;

        Map<LottoRank, Integer> result = calculator.calculateResults(lottos, winning, bonus);

        assertThat(result.get(LottoRank.FOURTH)).isEqualTo(1);
        assertThat(result.get(LottoRank.FIFTH)).isEqualTo(1);
    }

    @DisplayName("아무 번호도 일치하지 않으면 NONE으로 분류된다.")
    @Test
    void 일치번호없으면_NONE() {
        Lottos lottos = new Lottos(List.of(
                new Lotto(List.of(10, 11, 12, 13, 14, 15))
        ));
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        int bonus = 7;

        Map<LottoRank, Integer> result = calculator.calculateResults(lottos, winning, bonus);

        assertThat(result.get(LottoRank.NONE)).isEqualTo(1);
    }

    @DisplayName("여러 장의 로또 결과가 누적되어 올바른 개수로 집계된다.")
    @Test
    void 여러장_누적결과_확인() {
        Lottos lottos = new Lottos(List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), // 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)), // 2등
                new Lotto(List.of(1, 2, 3, 4, 5, 10)), // 3등
                new Lotto(List.of(1, 2, 3, 4, 40, 41)), // 4등
                new Lotto(List.of(1, 2, 3, 42, 43, 44)), // 5등
                new Lotto(List.of(10, 11, 12, 13, 14, 15)) // NONE
        ));

        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        int bonus = 7;

        Map<LottoRank, Integer> result = calculator.calculateResults(lottos, winning, bonus);

        assertThat(result.get(LottoRank.FIRST)).isEqualTo(1);
        assertThat(result.get(LottoRank.SECOND)).isEqualTo(1);
        assertThat(result.get(LottoRank.THIRD)).isEqualTo(1);
        assertThat(result.get(LottoRank.FOURTH)).isEqualTo(1);
        assertThat(result.get(LottoRank.FIFTH)).isEqualTo(1);
        assertThat(result.get(LottoRank.NONE)).isEqualTo(1);
    }


}
