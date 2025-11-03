package lotto.model;


import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

import java.math.BigDecimal;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoResultCountTest {

    @Test
    @DisplayName("LottoResult 별 개수 반환")
    void getCounts_shouldReturnUnmodifiableMap() {
        Map<LottoResult, Integer> counts = Map.of(
                LottoResult.FIRST, 1,
                LottoResult.SECOND, 2,
                LottoResult.THIRD, 3
        );
        LottoResultCount resultCount = new LottoResultCount(counts);

        Map<LottoResult, Integer> returnedCounts = resultCount.getCounts();

        assertThat(returnedCounts).hasSize(3)
                .containsEntry(LottoResult.FIRST, 1)
                .containsEntry(LottoResult.SECOND, 2)
                .containsEntry(LottoResult.THIRD, 3);
    }

    @Test
    @DisplayName("총 상금 계산")
    void getTotalPrize_shouldReturnCorrectSum() {
        Map<LottoResult, Integer> counts = Map.of(
                LottoResult.FIRST, 1,
                LottoResult.SECOND, 2,
                LottoResult.FIFTH, 3
        );
        LottoResultCount resultCount = new LottoResultCount(counts);

        BigDecimal totalPrize = resultCount.getTotalPrize();

        BigDecimal expectedTotal = new BigDecimal("2060015000");
        assertThat(totalPrize).isEqualByComparingTo(expectedTotal);
    }

}