package lotto.utils;

import lotto.LottoError;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AmountValidatorTest {

    @DisplayName("금액이 0 이하이면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {0, -1, -100})
    void 금액이_0_이하이면_예외가_발생한다(int amount) {
        assertThatThrownBy(() -> AmountValidator.validate(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(LottoError.INVALID_AMOUNT.getMessage());
    }

    @DisplayName("금액이 로또 가격 단위로 나누어 떨어지지 않으면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {100, 1500, 1250})
    void 금액이_로또_가격_단위로_나누어_떨어지지_않으면_예외가_발생한다(int amount) {
        assertThatThrownBy(() -> AmountValidator.validate(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(LottoError.INDIVISIBLE_AMOUNT.getMessage());
    }

    @DisplayName("금액이 양수이며 로또 가격 단위로 나누어 떨어지면 정상 동작한다")
    @ParameterizedTest
    @ValueSource(ints = {1000, 2000, 5000, 10000})
    void 금액이_양수이며_로또_가격_단위로_나누어_떨어지면_정상_동작한다(int amount) {
        // 예외가 발생하지 않음을 확인
        AmountValidator.validate(amount);
    }
}
