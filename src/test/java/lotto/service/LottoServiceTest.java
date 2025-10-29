package lotto.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.*;

class LottoServiceTest {

    private final LottoService lottoService = new LottoService();

    @DisplayName("구입 금액으로 구매 가능한 로또 개수를 계산한다 (amount / 1000)")
    @ParameterizedTest
    @CsvSource({
            "1000, 1",
            "8000, 8",
            "14000, 14",
            "999000, 999"
    })
    void calculateLottoCount_returnsCount(String amount, int expectedCount) {
        int count = lottoService.calculateLottoCount(Integer.parseInt(amount));
        assertThat(count).isEqualTo(expectedCount);
    }
}
