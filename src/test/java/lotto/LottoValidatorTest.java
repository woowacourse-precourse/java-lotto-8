package lotto;

import lotto.constants.ErrorMessage;
import lotto.constants.LottoGameConstants;
import lotto.util.LottoValidator;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThatCode;

class LottoValidatorTest {

    @Test
    void 구매금액이_0이면_예외() {
        assertThatThrownBy(() -> LottoValidator.validatePurchaseAmountRules(0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.AMOUNT_NOT_POSITIVE);
    }

    @Test
    void 구매금액이_음수이면_예외() {
        assertThatThrownBy(() -> LottoValidator.validatePurchaseAmountRules(-5000))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.AMOUNT_NOT_POSITIVE);
    }

    @Test
    void 구매금액이_1000원단위가_아니면_예외_2500() {
        assertThatThrownBy(() -> LottoValidator.validatePurchaseAmountRules(2500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.AMOUNT_NOT_DIVISIBLE);
    }

    @Test
    void 구매금액이_1000원단위가_아니면_예외_1001() {
        assertThatThrownBy(() -> LottoValidator.validatePurchaseAmountRules(1001))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.AMOUNT_NOT_DIVISIBLE);
    }

    @Test
    void 구매금액_정상입력_1000원_예외없음() {
        assertThatCode(() -> LottoValidator.validatePurchaseAmountRules(LottoGameConstants.LOTTO_PRICE))
                .doesNotThrowAnyException();
    }

    @Test
    void 구매금액_정상입력_5000원_예외없음() {
        assertThatCode(() -> LottoValidator.validatePurchaseAmountRules(5000))
                .doesNotThrowAnyException();
    }

    @Test
    void 구매금액_정상입력_12000원_예외없음() {
        assertThatCode(() -> LottoValidator.validatePurchaseAmountRules(12000))
                .doesNotThrowAnyException();
    }
}