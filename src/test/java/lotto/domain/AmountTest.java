package lotto.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import static lotto.message.ExceptionMessage.AMOUNT_NUMBER_EXCEPTION_MESSAGE;
import static lotto.message.ExceptionMessage.EMPTY_EXCEPTION_MESSAGE;

public class AmountTest {

    @Test
    void 구입금액이_비어있을_시_예외_처리() {
        String input = "";
        assertThatThrownBy(() -> new Amount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(EMPTY_EXCEPTION_MESSAGE.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"1500.3", "0", "-1000"})
    void 구입금액이_양의정수가_아닐_시_예외_처리() {
        String input = "Exception";
        assertThatThrownBy(() -> new Amount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(AMOUNT_NUMBER_EXCEPTION_MESSAGE.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"1500.3", "1234", "999", "1001", "-1", "0"})
    void 구입금액이_1000단위가_아닐_시_예외_처리(String input) {
        assertThatThrownBy(() -> new Amount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(AMOUNT_NUMBER_EXCEPTION_MESSAGE.getMessage());
    }

    @Test
    void 금액클래스에서_로또구입횟수_가져오기() {
        Amount amount = new Amount("8000");
        assertThat(amount.getCount())
                .isEqualTo(8);
    }
}
