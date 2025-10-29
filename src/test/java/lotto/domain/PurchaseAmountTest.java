package lotto.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.exception.ErrorCode;
import org.junit.jupiter.api.Test;

class PurchaseAmountTest {

    @Test
    void 구입_금액이_일정_단위가_아니면_예외가_발생한다() {
        int amount = PurchaseAmount.LOTTO_PRICE + 500;

        assertThatThrownBy(() -> new PurchaseAmount(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.INVALID_PURCHASE_UNIT.getMessage());
    }

    @Test
    void 구입_금액이_특정_금액_미만이면_예외가_발생한다() {
        int amount = PurchaseAmount.LOTTO_PRICE - 1;

        assertThatThrownBy(() -> new PurchaseAmount(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.INVALID_PURCHASE_MINIMUM.getMessage());
    }
}
