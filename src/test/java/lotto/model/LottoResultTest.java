package lotto.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

class LottoResultTest {

    @Test
    @DisplayName("정상 생성: 초기 맵 기반으로 모든 LottoRank를 0 기본값 포함")
    void testLottoResultCreation() {
        Map<LottoRank, Integer> initialCounts = new EnumMap<>(LottoRank.class);
        initialCounts.put(LottoRank.FIRST, 2);
        initialCounts.put(LottoRank.SECOND, 1);

        LottoResult result = new LottoResult(initialCounts);

        for (LottoRank rank : LottoRank.values()) {
            assertThat(result.countOf(rank)).isNotNull();
        }
    }

    @Test
    @DisplayName("countOf()가 정확한 값을 반환하는지 검증")
    void testCountOfReturnsCorrectValue() {
        Map<LottoRank, Integer> counts = new EnumMap<>(LottoRank.class);
        counts.put(LottoRank.THIRD, 3);
        counts.put(LottoRank.FOURTH, 4);

        LottoResult result = new LottoResult(counts);

        assertThat(result.countOf(LottoRank.THIRD)).isEqualTo(3);
        assertThat(result.countOf(LottoRank.FOURTH)).isEqualTo(4);
    }

    @Test
    @DisplayName("누락된 등수 키 접근 시 0을 반환하는지 확인")
    void testMissingRankReturnsZero() {
        Map<LottoRank, Integer> counts = new EnumMap<>(LottoRank.class);
        counts.put(LottoRank.FIFTH, 5);

        LottoResult result = new LottoResult(counts);

        assertThat(result.countOf(LottoRank.FIRST)).isZero();
        assertThat(result.countOf(LottoRank.SECOND)).isZero();
    }

    @Test
    @SuppressWarnings("ConstantConditions")
    @DisplayName("counts() 반환 맵이 불변인지 (UnsupportedOperationException 발생)")
    void testCountsMapIsImmutable() {
        Map<LottoRank, Integer> counts = new EnumMap<>(LottoRank.class);
        counts.put(LottoRank.FIRST, 1);

        LottoResult result = new LottoResult(counts);

        Map<LottoRank, Integer> returnedMap = result.counts();

        assertThatThrownBy(() -> returnedMap.put(LottoRank.SECOND, 2))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    @DisplayName("모든 LottoRank가 누락 없이 포함되어 있는지 확인")
    void testAllLottoRanksIncluded() {
        Map<LottoRank, Integer> counts = Collections.emptyMap();

        LottoResult result = new LottoResult(counts);

        for (LottoRank rank : LottoRank.values()) {
            assertThat(result.counts()).containsKey(rank);
        }
    }
}
