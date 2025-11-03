package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class PurchaseAmountTest {

    @DisplayName("구입 금액이 숫자가 아니면 예외가 발생한다.")
    @Test
    void 숫자가_아닌_입력값이면_예외가_발생한다() {
        assertThatThrownBy(() -> new PurchaseAmount("1000j"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.AMOUNT_NOT_NUMERIC.getMessage());
    }

    @DisplayName("구입 금액이 1000원 단위가 아니면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"900", "1001", "5500"})
    void 정해진_단위의_입력값이_아니면_예외가_발생한다(String input) {
        assertThatThrownBy(() -> new PurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.AMOUNT_INVALID_UNIT.getMessage());
    }

    @DisplayName("구입 금액이 0 이하이면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"0", "-1000"})
    void 금액이_0이하이면_예외가_발생한다(String input) {
        assertThatThrownBy(() -> new PurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.AMOUNT_NOT_POSITIVE.getMessage());
    }

    @DisplayName("유효한 구입 금액으로 객체가 생성된다.")
    @Test
    void 유효한_금액으로_객체를_생성한다() {
        String input = "10000";
        PurchaseAmount amount = new PurchaseAmount(input);
        assertThat(amount.getAmount()).isEqualTo(10000);
    }

    @DisplayName("구입 금액으로 로또 개수를 계산한다.")
    @Test
    void 구입_금액으로_로또_개수를_계산한다() {
        PurchaseAmount amount = new PurchaseAmount("50000");
        int count = amount.getLottoCount();
        assertThat(count).isEqualTo(50);
    }
}
