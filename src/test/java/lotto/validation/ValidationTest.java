package lotto.validation;

import lotto.exception.CustomException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidationTest {

    @Test
    @DisplayName("isNumber: null 입력 시 예외 발생")
    void isNumber_Null_ThrowsException() {
        // when & then
        CustomException exception = assertThrows(CustomException.class, () -> {
            Validation.isNumber(null);
        });

        assertEquals("[ERROR] 숫자를 입력해주세요.", exception.getMessage());
    }

    @Test
    @DisplayName("isNumber: 빈 문자열 입력 시 예외 발생")
    void isNumber_Empty_ThrowsException() {
        // when & then
        CustomException exception = assertThrows(CustomException.class, () -> {
            Validation.isNumber("");
        });

        assertEquals("[ERROR] 숫자를 입력해주세요.", exception.getMessage());
    }

    @Test
    @DisplayName("isNumber: 정상 문자열 입력 시 통과")
    void isNumber_ValidInput_DoesNotThrow() {
        // when & then
        assertDoesNotThrow(() -> {
            Validation.isNumber("8000");
        });
    }

    @Test
    @DisplayName("isAmountMoneyType: 1000 단위가 아닐 때 예외 발생")
    void isAmountMoneyType_InvalidAmount_ThrowsException() {
        // given
        Integer money = 1500;

        // when & then
        CustomException exception = assertThrows(CustomException.class, () -> {
            Validation.isAmountMoneyType(money);
        });

        assertEquals("[ERROR] 구매 가능 단위는 1,000원 단위 입니다.", exception.getMessage());
    }

    @Test
    @DisplayName("isAmountMoneyType: 1000 단위일 때 통과")
    void isAmountMoneyType_ValidAmount_DoesNotThrow() {
        // given
        Integer money = 8000;

        // when & then
        assertDoesNotThrow(() -> {
            Validation.isAmountMoneyType(money);
        });
    }
}