package lotto.domain.vo;

import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import lotto.exception.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PurchasePriceTest {

    @ParameterizedTest(name = "1000원 단위가 아닌 금액 {0} 입력 시 예외 발생")
    @ValueSource(ints = {0, 500, 1500, 999, -1000})
    void 금액이_1000원단위가_아니면_예외(int value) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new PurchasePrice(value))
                .withMessage(ErrorMessage.INPUT_AMOUNT_INVALID.toString());
    }

    @Test
    @DisplayName("정상적인 금액은 예외 없이 생성된다")
    void 정상적인_금액은_예외없이_생성된다() {
        // given & when
        PurchasePrice price = new PurchasePrice(8000);

        // then
        assertThat(price.getValue()).isEqualTo(8000);
    }

    @Test
    @DisplayName("0원은 예외로 처리된다")
    void 금액이_0원이면_예외() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new PurchasePrice(0))
                .withMessage(ErrorMessage.INPUT_AMOUNT_INVALID.toString());
    }
}