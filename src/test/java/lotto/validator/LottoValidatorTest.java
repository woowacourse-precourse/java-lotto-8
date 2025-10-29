package lotto.validator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LottoValidatorTest {

	@DisplayName("구입 금액이 1000원 단위의 양수면 예외가 발생하지 않는다.")
    @Test
    void 구입금액이_1000원단위_양수이면_예외발생X() {
        assertThatCode(() -> LottoValidator.validateMoney(1000))
                .doesNotThrowAnyException();
        assertThatCode(() -> LottoValidator.validateMoney(8000))
                .doesNotThrowAnyException();
    }

    @DisplayName("구입 금액이 0원 이하면 예외가 발생한다.")
    @Test
    void 구입금액이_0원_이하이면_예외발생() {
        assertThatThrownBy(() -> LottoValidator.validateMoney(0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> LottoValidator.validateMoney(-1000))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구입 금액이 1000원 단위가 아니면 예외가 발생한다.")
    @Test
    void 구입금액이_1000원단위가_아니면_예외발생() {
        assertThatThrownBy(() -> LottoValidator.validateMoney(1001))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> LottoValidator.validateMoney(8001))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
