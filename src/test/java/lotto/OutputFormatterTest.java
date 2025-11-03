package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class OutputFormatterTest {
    @Test
    void 로또_개수를_형식화한다() {
        String formatted = OutputFormatter.formatLottoCount(8);

        assertThat(formatted).isEqualTo("8개를 구매했습니다.");
    }

    @Test
    void 로또_번호를_형식화한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        String formatted = OutputFormatter.formatLottoNumbers(lotto);

        assertThat(formatted).isEqualTo("[1, 2, 3, 4, 5, 6]");
    }

    @Test
    void 당첨_통계를_형식화한다() {
        Map<WinningRank, Integer> rankCount = new HashMap<>();
        rankCount.put(WinningRank.FIFTH, 1);
        rankCount.put(WinningRank.FOURTH, 0);
        rankCount.put(WinningRank.THIRD, 0);
        rankCount.put(WinningRank.SECOND, 0);
        rankCount.put(WinningRank.FIRST, 0);

        String formatted = OutputFormatter.formatWinningStatistics(rankCount);

        assertThat(formatted).contains("3개 일치 (5,000원) - 1개");
        assertThat(formatted).contains("4개 일치 (50,000원) - 0개");
        assertThat(formatted).contains("5개 일치 (1,500,000원) - 0개");
        assertThat(formatted).contains("5개 일치, 보너스 볼 일치 (30,000,000원) - 0개");
        assertThat(formatted).contains("6개 일치 (2,000,000,000원) - 0개");
    }

    @Test
    void 수익률을_형식화한다() {
        String formatted = OutputFormatter.formatReturnRate(62.5);

        assertThat(formatted).isEqualTo("총 수익률은 62.5%입니다.");
    }

    @Test
    void 수익률이_100_퍼센트일_때_형식화한다() {
        String formatted = OutputFormatter.formatReturnRate(100.0);

        assertThat(formatted).isEqualTo("총 수익률은 100%입니다.");
    }

    @Test
    void 수익률이_소수점_첫째_자리가_있을_때_표시한다() {
        String formatted = OutputFormatter.formatReturnRate(62.5);

        assertThat(formatted).isEqualTo("총 수익률은 62.5%입니다.");
    }
}

