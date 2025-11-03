package lotto.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

class LottoRankTest {

    @Test
    @DisplayName("각 로또 등수의 상금이 올바르게 설정되어야 한다")
    void testPrizeAmounts() {
        assertAll("Prize amounts",
            () -> assertEquals(2_000_000_000, LottoRank.FIRST.getPrize()),
            () -> assertEquals(30_000_000, LottoRank.SECOND.getPrize()),
            () -> assertEquals(1_500_000, LottoRank.THIRD.getPrize()),
            () -> assertEquals(50_000, LottoRank.FOURTH.getPrize()),
            () -> assertEquals(5_000, LottoRank.FIFTH.getPrize()),
            () -> assertEquals(0, LottoRank.NONE.getPrize())
        );
    }

    @Test
    @DisplayName("각 로또 등수의 설명이 올바르게 설정되어야 한다")
    void testDescriptions() {
        assertAll("Descriptions",
            () -> assertEquals("6개 일치", LottoRank.FIRST.getDescription()),
            () -> assertEquals("5개 일치, 보너스 볼 일치", LottoRank.SECOND.getDescription()),
            () -> assertEquals("5개 일치", LottoRank.THIRD.getDescription()),
            () -> assertEquals("4개 일치", LottoRank.FOURTH.getDescription()),
            () -> assertEquals("3개 일치", LottoRank.FIFTH.getDescription()),
            () -> assertEquals("", LottoRank.NONE.getDescription())
        );
    }

    @Test
    @DisplayName("Verify total number of LottoRank constants is 6")
    void testNumberOfRanks() {
        assertEquals(6, LottoRank.values().length);
    }
}
