package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoOutputFormatterTest {

    @DisplayName("구입 개수를 'N개를 구매했습니다.' 형식으로 포맷한다")
    @Test
    void 구입개수_포맷() {
        String line = LottoOutputFormatter.formatPurchaseCount(8);
        assertThat(line).isEqualTo("8개를 구매했습니다.");
    }

    @DisplayName("로또 번호를 오름차순으로 [1, 3, 5, 14, 22, 45] 형식으로 포맷한다")
    @Test
    void 로또번호_포맷() {
        Lotto lotto = new Lotto(List.of(8, 21, 23, 41, 42, 43));
        String line = LottoOutputFormatter.formatLottoNumbers(lotto);
        assertThat(line).isEqualTo("[8, 21, 23, 41, 42, 43]");
    }

    @DisplayName("당첨 통계 헤더를 출력 형식에 맞게 포맷한다")
    @Test
    void 통계_헤더_포맷() {
        List<String> lines = LottoOutputFormatter.formatStatisticsHeader();
        assertThat(lines).containsExactly(
                "당첨 통계",
                "---"
        );
    }

    @DisplayName("등수별 통계를 요구 사항 형식으로 포맷한다")
    @Test
    void 등수별_통계_포맷() {
        Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
        counts.put(Rank.FIFTH, 1);   // 3개
        counts.put(Rank.FOURTH, 0);  // 4개
        counts.put(Rank.THIRD, 0);   // 5개
        counts.put(Rank.SECOND, 0);  // 5개 + 보너스
        counts.put(Rank.FIRST, 0);   // 6개

        List<String> lines = LottoOutputFormatter.formatStatisticsBody(counts);

        assertThat(lines).containsExactly(
                "3개 일치 (5,000원) - 1개",
                "4개 일치 (50,000원) - 0개",
                "5개 일치 (1,500,000원) - 0개",
                "5개 일치, 보너스 볼 일치 (30,000,000원) - 0개",
                "6개 일치 (2,000,000,000원) - 0개"
        );
    }

    @DisplayName("총 수익률을 '총 수익률은 62.5%입니다.' 형식으로 포맷한다")
    @Test
    void 수익률_포맷() {
        String line = LottoOutputFormatter.formatYield(62.5);
        assertThat(line).isEqualTo("총 수익률은 62.5%입니다.");
    }
}
