package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoBuyerTest {

    @DisplayName("로또 구매자를 생성할 때, 구입 금액이 1,000원으로 나누어 떨어지지 않으면 예외가 발생한다.")
    @Test
    void createBuyerWithInvalidPurchaseUnit() {
        String invalidPurchaseAmount = "1500";
        int lottoPrice = 1000;
        assertThatThrownBy(() -> new LottoBuyer(invalidPurchaseAmount, lottoPrice))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
    }

    @DisplayName("구입 금액이 숫자가 아니면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"abc", "1000a"})
    void createBuyerByNotNumber(String input) {
        int lottoPrice = 1000;
        assertThatThrownBy(() -> new LottoBuyer(input, lottoPrice))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입 금액은 숫자여야 합니다.");
    }

    @DisplayName("구입 금액이 0보다 작거나 같으면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"0", "-1000"})
    void createBuyerWithZeroOrNegativeAmount(String input) {
        int lottoPrice = 1000;
        assertThatThrownBy(() -> new LottoBuyer(input, lottoPrice))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입 금액은 0보다 커야 합니다.");
    }

    @DisplayName("구입 금액에 해당하는 로또 개수를 계산한다.")
    @Test
    void calculateLottoCount() {
        // given
        String purchaseAmount = "8000";
        int lottoPrice = 1000;
        LottoBuyer buyer = new LottoBuyer(purchaseAmount, lottoPrice);

        // when
        int lottoCount = buyer.getLottoCount();

        // then
        org.assertj.core.api.Assertions.assertThat(lottoCount).isEqualTo(8);
    }
}