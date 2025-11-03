package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static lotto.constants.ErrorMessage.INVALID_PURCHASE_AMOUNT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoPurchaseTest {

    @DisplayName("구입 금액이 1000원 단위가 아니면 예외가 발생한다")
    @Test
    void 금액_단위_검증() {
        assertThatThrownBy(() -> new LottoPurchase(1500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(INVALID_PURCHASE_AMOUNT);
    }

    @DisplayName("구입 금액으로 구매 가능한 로또 개수를 계산한다")
    @Test
    void 로또_개수_계산() {
        LottoPurchase purchase = new LottoPurchase(5000);
        assertThat(purchase.getLottoCount()).isEqualTo(5);
    }
}