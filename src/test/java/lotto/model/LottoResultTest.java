package lotto.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static lotto.model.Prize.*;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class LottoResultTest {

    private LottoResult result;

    @BeforeEach
    void setUp() {
        result = new LottoResult(List.of(0, 0, 0, 0, 0, 0, 1), 0);
    }

    @DisplayName("구매 금액과 비교해서 당첨 금액의 이득 비율을 계산")
    @Test
    void calculateEarningsRate() {
        double s = result.calculateEarningsRate(new PayAmount(10000));
        assertThat(result.calculateEarningsRate(new PayAmount(10000))).isEqualTo(2_000_000_000.0 / 10_000 * 100);
    }

}