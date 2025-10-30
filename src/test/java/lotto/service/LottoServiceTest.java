package lotto.service;

import static lotto.exception.LottoErrorMessage.INVALID_UNIT_OF_MONEY;
import static lotto.exception.LottoErrorMessage.TOO_LITTLE_MONEY;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class LottoServiceTest {

    @Test
    void 돈이_1000원_단위가_아니면_예외를_발생시킨다() {
        // given
        LottoService lottoService = new LottoService();
        int money = 10100;

        // when & then
        assertThatThrownBy(() -> lottoService.purchases(money))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(INVALID_UNIT_OF_MONEY.getMessage());
    }

    @Test
    void 돈이_1000원_이하면_예외를_발생시킨다() {
        // given
        LottoService lottoService = new LottoService();
        int money = 500;

        // when & then
        assertThatThrownBy(() -> lottoService.purchases(money))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(TOO_LITTLE_MONEY.getMessage());
    }
}