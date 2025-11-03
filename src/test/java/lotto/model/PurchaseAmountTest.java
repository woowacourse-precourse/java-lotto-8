package lotto.model;

import lotto.model.exception.ModelErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

class PurchaseAmountTest {
    @Test
    @DisplayName("구매 금액을 저장한다")
    void success_savePurchaseAmountTest() {
        // given
        int value = 10000;
        // when
        PurchaseAmount purchaseAmount = PurchaseAmount.of(value);
        // then
        assertThat(purchaseAmount.purchaseAmount()).isEqualTo(value);
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 0})
    @DisplayName("금액이 양의 정수가 아닐 때 예외를 던진다")
    void fail_validatePurchaseAmountTest(int value) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> PurchaseAmount.of(value))
                .withMessage(ModelErrorMessage.NOT_POSITIVE_INTEGER.getMessage());
    }

    @Test
    @DisplayName("금액이 " + LottoFeature.PRICE + "으로 나누어 떨어지지 않으면 예외를 던진다")
    void fail_purchaseAmountNotDivisibleByLottoPriceTest() {
        // given
        int value = LottoFeature.PRICE + 1;
        // when
        assertThatIllegalArgumentException()
                .isThrownBy(() -> PurchaseAmount.of(value))
                .withMessage(ModelErrorMessage.NOT_DIVISIBLE_BY_LOTTO_PRICE.getMessage());
    }

    @Test
    @DisplayName("구입 금액을 " + LottoFeature.PRICE + "으로 나누어 개수를 구한다")
    void success_calculateLottoAmountByDivisionTest() {
        // given
        int value = LottoFeature.PRICE * 10;

        // when
        PurchaseAmount purchaseAmount = PurchaseAmount.of(value);
        int lottoAmount = purchaseAmount.calculateLottoAmount();
        // then
        assertThat(lottoAmount).isEqualTo(10);
    }

}