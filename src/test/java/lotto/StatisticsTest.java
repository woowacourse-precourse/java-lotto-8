package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.Map;
import lotto.common.snapshot.Statistics;
import lotto.model.Rank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class StatisticsTest {
    @DisplayName("MISS를 제외한 등수 요약이 올바르게 포맷된다")
    @Test
    void formattedSummary_낙첨제외_출력_검증() {
        Map<Rank, Long> snapshot = new EnumMap<>(Rank.class);
        snapshot.put(Rank.FIFTH, 1L);
        snapshot.put(Rank.FOURTH, 0L);
        snapshot.put(Rank.THIRD, 2L);
        snapshot.put(Rank.SECOND, 0L);
        snapshot.put(Rank.FIRST, 1L);
        snapshot.put(Rank.MISS, 99L); // 낙첨은 출력에서 제외되어야 함

        BigDecimal yield = new BigDecimal("62.5");
        Statistics statistics = new Statistics(snapshot, yield);

        String result = statistics.formattedSummary();

        assertThat(result)
                .contains("3개 일치 (5,000원) - 1개")
                .contains("5개 일치, 보너스 볼 일치 (30,000,000원) - 0개")
                .contains("6개 일치 (2,000,000,000원) - 1개")
                .doesNotContain("MISS")
                .contains("총 수익률은 62.5%입니다.");
    }

    @DisplayName("빈 스냅샷이어도 MISS 제외 및 수익률 출력은 정상")
    @Test
    void formattedSummary_빈맵_출력_검증() {
        Statistics statistics = new Statistics(Map.of(), new BigDecimal("100.0"));

        String result = statistics.formattedSummary();
        
        assertThat(result)
                .contains("총 수익률은 100.0%입니다.")
                .doesNotContain("MISS");
    }
}
