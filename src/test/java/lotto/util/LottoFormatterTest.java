package lotto.util;

import lotto.model.LottoRank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.text.NumberFormat;

import static org.junit.jupiter.api.Assertions.*;

class LottoFormatterTest {

    @Test
    @DisplayName("formatRankResult: 등수, 상금, 개수를 올바르게 포맷해야 한다")
    void formatRankResult_formatsProperly() {
        // given
        LottoRank rank = LottoRank.FIRST;

        // when
        String result = LottoFormatter.formatRankResult(rank, 2);

        // then
        assertTrue(result.contains(rank.getDescription()));
        String formattedPrize = NumberFormat.getInstance().format(rank.getPrize());
        assertTrue(result.contains("(" + formattedPrize + "원)"));
        assertTrue(result.endsWith("2개"));
    }

    @Test
    @DisplayName("formatProfitRate: 수익률을 소수점 한 자리까지 포맷해야 한다")
    void formatProfitRate_formatsProperly() {
        // given
        double rate = 62.5;

        // when
        String result = LottoFormatter.formatProfitRate(rate);

        // then
        assertEquals("총 수익률은 62.5%입니다.", result);
    }
}
