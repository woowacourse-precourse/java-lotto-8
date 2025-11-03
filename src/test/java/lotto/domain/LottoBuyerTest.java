package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoBuyerTest {

    @DisplayName("로또 구매자를 생성할 때, 구입 금액이 1,000원으로 나누어 떨어지지 않으면 예외가 발생한다.")
    @Test
    void createBuyerWithInvalidPurchaseUnit() {
        String invalidPurchaseAmount = "1500";
        int lottoPrice = 1000;
        
        assertThatThrownBy(() -> new LottoBuyer(invalidPurchaseAmount, lottoPrice))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
