package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

class LottoStatisticsTest {
    @DisplayName("LottoStatistics를 생성할 수 있다")
    @Test
    void LottoStatistics를_생성할_수_있다() {
        Map<Prize, Integer> statistics = new EnumMap<>(Prize.class);
        statistics.put(Prize.FIFTH, 1);
        statistics.put(Prize.FOURTH, 0);

        assertThatCode(() -> new LottoStatistics(statistics))
                .doesNotThrowAnyException();
    }

    @DisplayName("특정 등수의 당첨 개수를 조회할 수 있다")
    @Test
    void 특정_등수의_당첨_개수를_조회한다() {
        Map<Prize, Integer> statistics = new EnumMap<>(Prize.class);
        statistics.put(Prize.FIFTH, 3);
        statistics.put(Prize.FOURTH, 2);
        statistics.put(Prize.THIRD, 1);

        LottoStatistics lottoStatistics = new LottoStatistics(statistics);

        assertThat(lottoStatistics.getCount(Prize.FIFTH)).isEqualTo(3);
        assertThat(lottoStatistics.getCount(Prize.FOURTH)).isEqualTo(2);
        assertThat(lottoStatistics.getCount(Prize.THIRD)).isEqualTo(1);
    }

    @DisplayName("통계에 없는 등수는 0을 반환한다")
    @Test
    void 통계에_없는_등수는_0을_반환한다() {
        Map<Prize, Integer> statistics = new EnumMap<>(Prize.class);
        statistics.put(Prize.FIFTH, 1);

        LottoStatistics lottoStatistics = new LottoStatistics(statistics);

        assertThat(lottoStatistics.getCount(Prize.FIRST)).isEqualTo(0);
        assertThat(lottoStatistics.getCount(Prize.SECOND)).isEqualTo(0);
    }

    @DisplayName("총 상금을 계산한다")
    @Test
    void 총_상금을_계산한다() {
        Map<Prize, Integer> statistics = new EnumMap<>(Prize.class);
        statistics.put(Prize.FIFTH, 2);    // 5,000 * 2 = 10,000
        statistics.put(Prize.FOURTH, 1);   // 50,000 * 1 = 50,000
        statistics.put(Prize.THIRD, 1);    // 1,500,000 * 1 = 1,500,000

        LottoStatistics lottoStatistics = new LottoStatistics(statistics);

        int totalPrize = lottoStatistics.getTotalPrize();

        assertThat(totalPrize).isEqualTo(1_560_000);
    }

    @DisplayName("당첨이 없으면 총 상금은 0이다")
    @Test
    void 당첨이_없으면_총_상금은_0이다() {
        Map<Prize, Integer> statistics = new EnumMap<>(Prize.class);
        statistics.put(Prize.NONE, 5);

        LottoStatistics lottoStatistics = new LottoStatistics(statistics);

        int totalPrize = lottoStatistics.getTotalPrize();

        assertThat(totalPrize).isEqualTo(0);
    }

    @DisplayName("통계 Map을 조회할 수 있다")
    @Test
    void 통계_Map을_조회한다() {
        Map<Prize, Integer> statistics = new EnumMap<>(Prize.class);
        statistics.put(Prize.FIFTH, 2);
        statistics.put(Prize.FOURTH, 1);

        LottoStatistics lottoStatistics = new LottoStatistics(statistics);

        Map<Prize, Integer> result = lottoStatistics.getStatistics();

        assertThat(result).hasSize(2);
        assertThat(result.get(Prize.FIFTH)).isEqualTo(2);
        assertThat(result.get(Prize.FOURTH)).isEqualTo(1);
    }

    @DisplayName("반환된 통계 Map은 원본과 독립적이다")
    @Test
    void 반환된_통계_Map은_원본과_독립적이다() {
        Map<Prize, Integer> statistics = new EnumMap<>(Prize.class);
        statistics.put(Prize.FIFTH, 2);

        LottoStatistics lottoStatistics = new LottoStatistics(statistics);

        Map<Prize, Integer> result = lottoStatistics.getStatistics();
        result.put(Prize.FIFTH, 999);  // 반환된 Map 수정

        assertThat(lottoStatistics.getCount(Prize.FIFTH)).isEqualTo(2);  // 원본은 그대로
    }
}