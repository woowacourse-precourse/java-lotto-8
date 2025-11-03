package lotto.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class LottoResultTest {

    private LottoResult result;

    @BeforeEach
    void setUp() {
        result = new LottoResult(Map.of(Prize.first, 1));
    }

    @DisplayName("구매 금액과 비교해서 당첨 금액의 이득 비율을 계산")
    @Test
    void calculateEarningsRate() {
        assertThat(result.calculateEarningsRate(new PayAmount(10000))).isEqualTo(2_000_000_000.0 / 10_000 * 100);
    }

}