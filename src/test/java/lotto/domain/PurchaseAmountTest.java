package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PurchaseAmountTest {

    @DisplayName("구입 금액이 숫자가 아니면 예외가 발생한다.")
    @Test
    void 구입_금액이_숫자가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> PurchaseAmount.from("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("구입 금액이 1000원 단위가 아니면 예외가 발생한다.")
    @Test
    void 구입_금액이_1000원_단위가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> PurchaseAmount.from("1500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("구입 금액이 0원 이하면 예외가 발생한다.")
    @Test
    void 구입_금액이_0원_이하면_예외가_발생한다() {
        assertThatThrownBy(() -> PurchaseAmount.from("0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("유효한 구입 금액이면 객체가 정상적으로 생성된다.")
    @Test
    void 유효한_구입_금액이면_객체가_정상적으로_생성된다() {
        PurchaseAmount amount = PurchaseAmount.from("8000");
        
        assertThat(amount.getAmount()).isEqualTo(8000);
    }
}

