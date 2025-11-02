package lotto.validation;

import lotto.io.constant.ErrorMessage;
import lotto.io.constant.LottoUnit;
import lotto.io.validator.LottoInputValidator;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PaymentAmountInputTest {

    private final LottoInputValidator lottoInputValidator = new LottoInputValidator();

    @Test
    @DisplayName("구매 금액이 1000의 배수인 경우, 정상 처리")
    void validPaymentAmount() {
        //given
        int paymentAmount = LottoUnit.LOTTO_PRICE.getUnit() * 5;
        String paymentAmountInput = String.valueOf(paymentAmount);
        //when
        int res = lottoInputValidator.validatePayment(paymentAmountInput);
        //then
        Assertions.assertThat(res).isEqualTo(paymentAmount);
    }

    @Test
    @DisplayName("구매 금액이 0인 경우, IllegalArgumentException(NON_POSITIVE_ERROR) 발생")
    void invalidPaymentAmount1() {
        //given
        int paymentAmount = 0;
        String paymentAmountInput = String.valueOf(paymentAmount);

        //when & then
        Assertions.assertThatThrownBy(() -> lottoInputValidator.validatePayment(paymentAmountInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.NON_POSITIVE_ERROR.getMessage());
    }

    @Test
    @DisplayName("구매 금액이 음수인 경우, IllegalArgumentException(NON_POSITIVE_ERROR) 발생")
    void invalidPaymentAmount2() {
        //given
        int paymentAmount = -1000;
        String paymentAmountInput = String.valueOf(paymentAmount);

        //when & then
        Assertions.assertThatThrownBy(() -> lottoInputValidator.validatePayment(paymentAmountInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.NON_POSITIVE_ERROR.getMessage());
    }

    @Test
    @DisplayName("구매 금액이 숫자가 아닌 경우, IllegalArgumentException(NON_POSITIVE_ERROR) 발생")
    void nonNumberPaymentAmount() {
        //given
        String paymentAmountInput = "1000j";

        //when & then
        Assertions.assertThatThrownBy(() -> lottoInputValidator.validatePayment(paymentAmountInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.NON_POSITIVE_ERROR.getMessage());
    }

    @Test
    @DisplayName("구매 금액이 1000의 배수가 아닌 경우, IllegalArgumentException(UNIT_ERROR) 발생")
    void paymentAmountNonMultipleOfUnit() {
        //given
        int paymentAmount = 1500;
        String paymentAmountInput = String.valueOf(paymentAmount);

        //when & then
        Assertions.assertThatThrownBy(() -> lottoInputValidator.validatePayment(paymentAmountInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.UNIT_ERROR.getMessage());
    }

}
