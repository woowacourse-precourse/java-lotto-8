package lotto.validation;

import lotto.error.ErrorMessages;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LottoNumberValidatorTest {

    private final LottoNumberValidator validator = new LottoNumberValidator();

    @Test
    @DisplayName("정상 입력(중복 없음, 1~45 범위, 6개)이면 그대로 반환한다")
    void validNumbers_success() {
        List<Integer> input = List.of(1, 2, 3, 4, 5, 6);
        List<Integer> validated = validator.validate(input);
        assertEquals(input, validated);
    }

    @Test
    @DisplayName("경계값(1, 45) 포함해도 유효하면 통과한다")
    void boundaryValues_success() {
        List<Integer> input = List.of(1, 10, 20, 30, 40, 45);
        assertDoesNotThrow(() -> validator.validate(input));
    }

    @Test
    @DisplayName("6개가 아니면 예외가 발생한다")
    void sizeNotSix_throws() {
        IllegalArgumentException ex1 = assertThrows(
                IllegalArgumentException.class,
                () -> validator.validate(List.of(1, 2, 3, 4, 5)) // 5개
        );
        assertTrue(ex1.getMessage().contains(ErrorMessages.INVALID_LOTTO_NUMBER_COUNT));

        IllegalArgumentException ex2 = assertThrows(
                IllegalArgumentException.class,
                () -> validator.validate(List.of(1, 2, 3, 4, 5, 6, 7)) // 7개
        );
        assertTrue(ex2.getMessage().contains(ErrorMessages.INVALID_LOTTO_NUMBER_COUNT));
    }

    @Test
    @DisplayName("범위를 벗어난 숫자(0 또는 46 이상)가 있으면 예외가 발생한다")
    void outOfRange_throws() {
        IllegalArgumentException low = assertThrows(
                IllegalArgumentException.class,
                () -> validator.validate(List.of(0, 2, 3, 4, 5, 6))
        );
        assertTrue(low.getMessage().contains(ErrorMessages.INVALID_LOTTO_NUMBER_RANGE));

        IllegalArgumentException high = assertThrows(
                IllegalArgumentException.class,
                () -> validator.validate(List.of(1, 2, 3, 4, 5, 46))
        );
        assertTrue(high.getMessage().contains(ErrorMessages.INVALID_LOTTO_NUMBER_RANGE));
    }

    @Test
    @DisplayName("중복된 숫자가 있으면 예외가 발생한다")
    void duplicatedNumbers_throws() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> validator.validate(List.of(1, 1, 2, 3, 4, 5))
        );
        assertTrue(ex.getMessage().contains(ErrorMessages.DUPLICATE_LOTTO_NUMBER));
    }

    @Test
    @DisplayName("null 입력이면 NPE가 발생한다(현재 구현 기준)")
    void nullInput_npe() {
        assertThrows(NullPointerException.class, () -> validator.validate(null));
    }
}
