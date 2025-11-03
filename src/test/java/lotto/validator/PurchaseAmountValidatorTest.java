package lotto.validator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static lotto.enums.ErrorMessages.PURCHASE_AMOUNT_NOT_NUMBER;
import static lotto.enums.ErrorMessages.PURCHASE_AMOUNT_RANGE_ERROR;
import static lotto.enums.ErrorMessages.UNITS_OF_LOTTO;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PurchaseAmountValidatorTest {

    @Test
    @DisplayName("[SUCCESS] 숫자 문자열을 공백 제거 후 long 으로 파싱한다")
    void parseLong_success() {
        // given & when
        long result = PurchaseAmountValidator.parseLong("  12345  ");

        // then
        assertThat(result).isEqualTo(12345L);
    }

    @ParameterizedTest
    @DisplayName("[ERROR] 숫자가 아니면 IllegalArgumentException을 던진다")
    @ValueSource(strings = {"12a34", "   "})
    void parseLong_notNumber_throwsException(String input) {
        // given & when & then
        assertThatThrownBy(() -> PurchaseAmountValidator.parseLong(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(PURCHASE_AMOUNT_NOT_NUMBER.getMessage());
    }

    @ParameterizedTest
    @DisplayName("[SUCCESS] 10자리 미만의 숫자 문자열은 통과한다")
    @ValueSource(strings = {"123456789", "  1000  "})
    void validateAmountRange_validLength(String input) {
        // given & when & then
        PurchaseAmountValidator.validateAmountRange(input);
    }

    @ParameterizedTest
    @DisplayName("[ERROR] 10자리 이상의 숫자는 범위 초과 예외를 던진다")
    @ValueSource(strings = {"1234567890", "   12345678901   "})
    void validateAmountRange_tooLong_throwsException(String input) {
        // given & when & then
        assertThatThrownBy(() -> PurchaseAmountValidator.validateAmountRange(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(PURCHASE_AMOUNT_RANGE_ERROR.getMessage());
    }

    @ParameterizedTest
    @DisplayName("[ERROR] 숫자가 아닌 문자가 포함되면 예외를 던진다")
    @ValueSource(strings = {"10a00", ""})
    void validateAmountRange_notNumeric_throwsException(String input) {
        // given & when & then
        assertThatThrownBy(() -> PurchaseAmountValidator.validateAmountRange(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(PURCHASE_AMOUNT_NOT_NUMBER.getMessage());
    }

    @Test
    @DisplayName("[SUCCESS] 1000원 단위인 경우 그대로 금액을 반환한다")
    void validateAmountUnit_validUnit() {
        // given & when
        long result = PurchaseAmountValidator.validateAmountUnit(3_000L);

        // then
        assertThat(result).isEqualTo(3_000L);
    }

    @ParameterizedTest
    @DisplayName("[ERROR] 1000원 단위가 아니면 예외를 던진다")
    @ValueSource(longs = {1_500L, 999L})
    void validateAmountUnit_invalidUnit_throwsException(long amount) {
        // given & when & then
        assertThatThrownBy(() -> PurchaseAmountValidator.validateAmountUnit(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(UNITS_OF_LOTTO.getMessage());
    }
}