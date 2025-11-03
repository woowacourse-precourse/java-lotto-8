package lotto.validation;

import lotto.error.ErrorMessages;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BonusNumberValidatorTest {

    private final BonusNumberValidator validator = new BonusNumberValidator();

    @Test
    @DisplayName("보너스 번호가 유효한 범위(1~45)이면 그대로 반환된다")
    void validBonusNumber() {
        assertEquals(1, validator.validate(1));
        assertEquals(45, validator.validate(45));
        assertEquals(23, validator.validate(23));
    }

    @Test
    @DisplayName("보너스 번호가 1보다 작거나 45보다 크면 예외가 발생한다")
    void invalidBonusNumberOutOfRange() {
        IllegalArgumentException ex1 = assertThrows(
                IllegalArgumentException.class,
                () -> validator.validate(0)
        );
        assertTrue(ex1.getMessage().contains(ErrorMessages.INVALID_LOTTO_NUMBER_RANGE));

        IllegalArgumentException ex2 = assertThrows(
                IllegalArgumentException.class,
                () -> validator.validate(46)
        );
        assertTrue(ex2.getMessage().contains(ErrorMessages.INVALID_LOTTO_NUMBER_RANGE));
    }

    @Test
    @DisplayName("보너스 번호가 null이면 예외가 발생한다")
    void nullBonusNumberThrows() {
        assertThrows(NullPointerException.class, () -> validator.validate(null));
    }
}
