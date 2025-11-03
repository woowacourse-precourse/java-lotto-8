package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoPurchaseTest {

    @Test
    @DisplayName("8000원으로 로또 8개를 구매할 수 있다")
    void test_purchase_8000() {
        LottoPurchase purchase = new LottoPurchase(8000);
        assertThat(purchase.getCount()).isEqualTo(8);
    }

    @Test
    @DisplayName("1000원으로 로또 1개를 구매할 수 있다")
    void test_purchase_1000() {
        LottoPurchase purchase = new LottoPurchase(1000);
        assertThat(purchase.getCount()).isEqualTo(1);
    }

    @Test
    @DisplayName("1500원은 1000원 단위가 아니므로 예외가 발생한다")
    void test_purchase_1500_invalid() {
        assertThatThrownBy(() -> new LottoPurchase(1500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 구입 금액은 1,000원 단위여야 합니다.");
    }

    @ParameterizedTest
    @ValueSource(ints = {100, 500, 1500, 5000, 9999})
    @DisplayName("1000원 단위가 아닌 금액은 예외가 발생한다")
    void test_purchase_invalid_amount(int amount) {
        assertThatThrownBy(() -> new LottoPurchase(amount))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("0원 이하는 예외가 발생한다")
    void test_purchase_zero_or_negative() {
        assertThatThrownBy(() -> new LottoPurchase(0))
                .isInstanceOf(IllegalArgumentException.class);
    }
}