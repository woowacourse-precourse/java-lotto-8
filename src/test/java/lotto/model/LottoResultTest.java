package lotto.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {

    private Map<LottoRank, Integer> pouch;

    @BeforeEach
    void setUp() {
        pouch = new EnumMap<>(LottoRank.class);
        pouch.put(LottoRank.FIRST, 1);
        pouch.put(LottoRank.SECOND, 0);
        pouch.put(LottoRank.THIRD, 0);
        pouch.put(LottoRank.FOURTH, 0);
        pouch.put(LottoRank.FIFTH, 0);
        pouch.put(LottoRank.NONE, 0);
    }


    @Test
    void revenue() {
        LottoResult result = new LottoResult(pouch);
        int buyAmount = 100_000;
        double revenue = result.revenue(buyAmount);
        assertThat(revenue).isEqualTo(2000000.0);
    }

    @Test
    void removeNone() {
        LottoResult result = new LottoResult(pouch);
        Map<LottoRank, Integer> filtered = result.removeNone();
        assertThat(filtered).doesNotContainKey(LottoRank.NONE);
        assertThat(filtered).containsKeys(
                LottoRank.FIRST, LottoRank.SECOND, LottoRank.THIRD,
                LottoRank.FOURTH, LottoRank.FIFTH);
    }
}