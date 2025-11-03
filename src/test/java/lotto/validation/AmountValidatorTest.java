package lotto.validation;

import lotto.error.ErrorMessages;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AmountValidatorTest {

    private final AmountValidator validator = new AmountValidator();

    @Test
    @DisplayName("숫자 문자열이면 정수로 파싱된다")
    void parseNumericString() {
        assertEquals(8000, validator.validate("8000"));
        assertEquals(-1000, validator.validate("-1000")); // 도메인 검증은 Money.of에서 수행
        assertEquals(0, validator.validate("0"));
    }

    @Test
    @DisplayName("숫자가 아닌 입력은 예외가 발생한다")
    void nonNumericThrows() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> validator.validate("1000j")
        );
        assertTrue(ex.getMessage().contains(ErrorMessages.INVALID_AMOUNT_FORMAT));
    }

    @Test
    @DisplayName("빈 문자열/공백/포맷이 맞지 않으면 예외가 발생한다")
    void emptyOrBadFormatThrows() {
        assertThrows(IllegalArgumentException.class, () -> validator.validate(""));
        assertThrows(IllegalArgumentException.class, () -> validator.validate(" "));
        assertThrows(IllegalArgumentException.class, () -> validator.validate("1,000")); // 콤마 포함은 숫자 아님
        assertThrows(IllegalArgumentException.class, () -> validator.validate("8 000"));
        assertThrows(IllegalArgumentException.class, () -> validator.validate("8.000"));
    }
}
