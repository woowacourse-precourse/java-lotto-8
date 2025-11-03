package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PurchaseAmountTest {

    @DisplayName("구매 금액이 정상 범위이면 생성된다")
    @Test
    void 구매_금액이_정상_범위이면_생성된다() {
        PurchaseAmount purchaseAmount = new PurchaseAmount("1000");
        assertThat(purchaseAmount.getAmount()).isEqualTo(1000);
    }

    @DisplayName("구매 금액이 숫자가 아니면 예외가 발생한다")
    @Test
    void 구매_금액이_숫자가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> new PurchaseAmount("1000j"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("구매 금액이 1,000원보다 작으면 예외가 발생한다")
    @Test
    void 구매_금액이_1000원보다_작으면_예외가_발생한다() {
        assertThatThrownBy(() -> new PurchaseAmount("500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("구매 금액이 1,000원 단위가 아니면 예외가 발생한다")
    @Test
    void 구매_금액이_1000원_단위가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> new PurchaseAmount("1500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("구매 금액에 따라 올바른 로또 개수를 계산한다")
    @Test
    void 구매_금액에_따라_올바른_로또_개수를_계산한다() {
        PurchaseAmount purchaseAmount1 = new PurchaseAmount("1000");
        PurchaseAmount purchaseAmount2 = new PurchaseAmount("5000");
        PurchaseAmount purchaseAmount3 = new PurchaseAmount("8000");

        assertThat(purchaseAmount1.calculateLottoCount()).isEqualTo(1);
        assertThat(purchaseAmount2.calculateLottoCount()).isEqualTo(5);
        assertThat(purchaseAmount3.calculateLottoCount()).isEqualTo(8);
    }
}

