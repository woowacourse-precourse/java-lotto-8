package lotto.service;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoServiceTest {
    private final LottoService lottoService = new LottoService();

    @Test
    @DisplayName("구입 금액이 숫자가 아니면 예외가 발생한다")
    void validateMoneyWithNonNumber() {
        assertThatThrownBy(() -> lottoService.validateAndParseMoney("10k"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("구입 금액이 1000원 단위가 아니면 예외가 발생한다")
    void validateMoneyWithInvalidUnit() {
        assertThatThrownBy(() -> lottoService.validateAndParseMoney("1500"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("구입 금액이 1000원 미만이면 예외가 발생한다")
    void validateMoneyWithLessThanMin() {
        assertThatThrownBy(() -> lottoService.validateAndParseMoney("500"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
