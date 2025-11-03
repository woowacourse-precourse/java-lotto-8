// src/test/java/lotto/service/PurchaseAmountValidatorTest.java
package lotto.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class PurchaseAmountValidatorTest {

    @DisplayName("구입 금액이 숫자가 아니면 예외가 발생한다")
    @Test
    void 숫자가_아니면_예외() {
        assertThatThrownBy(() -> PurchaseAmountValidator.validate("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("구입 금액이 1000 미만이면 예외가 발생한다")
    @Test
    void 천원_미만이면_예외() {
        assertThatThrownBy(() -> PurchaseAmountValidator.validate("0"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> PurchaseAmountValidator.validate("-1000"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구입 금액이 1000원 단위가 아니면 예외가 발생한다")
    @Test
    void 천원단위_아니면_예외() {
        assertThatThrownBy(() -> PurchaseAmountValidator.validate("1500"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> PurchaseAmountValidator.validate("2500"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("정상 입력일 경우 정수 금액을 반환한다")
    @Test
    void 정상_입력은_정수_반환() {
        int amount = PurchaseAmountValidator.validate("8000");
        assertThat(amount).isEqualTo(8000);
    }
}
