package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import lotto.adapter.ResultFormatter;
import lotto.domain.rule.LottoRank;
import org.junit.jupiter.api.Test;

class ResultFormatterTest {

    @Test
    void 등수_문자열_포맷팅() {
        ResultFormatter f = new ResultFormatter();

        assertThat(f.formatRankCount(LottoRank.FIFTH, 1)).isEqualTo("3개 일치 (5,000원) - 1개");
        assertThat(f.formatRankCount(LottoRank.FOURTH, 0)).isEqualTo("4개 일치 (50,000원) - 0개");
        assertThat(f.formatRankCount(LottoRank.THIRD, 0)).isEqualTo("5개 일치 (1,500,000원) - 0개");
        assertThat(f.formatRankCount(LottoRank.SECOND, 0)).isEqualTo("5개 일치, 보너스 볼 일치 (30,000,000원) - 0개");
        assertThat(f.formatRankCount(LottoRank.FIRST, 0)).isEqualTo("6개 일치 (2,000,000,000원) - 0개");
    }

    @Test
    void 수익률_문자열_포맷팅() {
        ResultFormatter f = new ResultFormatter();

        assertThat(f.formatProfitRate(62.5)).isEqualTo("총 수익률은 62.5%입니다.");
        assertThat(f.formatProfitRate(100.0)).isEqualTo("총 수익률은 100.0%입니다.");
    }
}
