package lotto;

import lotto.Validate.PurchaseAmount;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class PurchaseAmountTest {
    @DisplayName("정상 입력시 구매 장수를 반환한다.")
    @Test
    void 정상_입력시_구매_장수를_반환한다() {
        assertThat(PurchaseAmount.validate("8000")).isEqualTo(8);
    }

    @DisplayName("숫자가 아니면 예외가 발생한다.")
    @Test
    void 숫자가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> PurchaseAmount.validate("1000j"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @DisplayName("천원 단위가 아니면 예외가 발생한다.")
    @Test
    void 천원_단위가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> PurchaseAmount.validate("1500"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}


