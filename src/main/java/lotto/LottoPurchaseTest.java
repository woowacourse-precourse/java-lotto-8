package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoPurchaseTest {

    @DisplayName("구입 금액이 1000원 단위로 나누어 떨어지지 않으면 예외가 발생한다.")
    @Test
    void validatePurchaseAmount_NotThousandUnit() {
        LottoPurchase lottoPurchase = new LottoPurchase();
        int invalidAmount = 14500;

        assertThatThrownBy(() -> lottoPurchase.calculateLottoCount(invalidAmount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입 금액은 1000원 단위로 입력해야 합니다.");
    }

    @DisplayName("구입 금액이 0 이하이면 예외가 발생한다.")
    @Test
    void validatePurchaseAmount_ZeroOrNegative() {
        LottoPurchase lottoPurchase = new LottoPurchase();
        int invalidAmount = 0; // 0원 입력 시 테스트

        assertThatThrownBy(() -> lottoPurchase.calculateLottoCount(invalidAmount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입 금액은 양수여야 합니다.");
    }

    @DisplayName("정상적인 구입 금액일 경우 로또 개수를 정확히 계산한다.")
    @Test
    void calculateLottoCount_ValidAmount() {
        LottoPurchase lottoPurchase = new LottoPurchase();
        int validAmount = 14000;
        int expectedCount = 14;

        int actualCount = lottoPurchase.calculateLottoCount(validAmount);

        assertThat(actualCount).isEqualTo(expectedCount);
    }
}