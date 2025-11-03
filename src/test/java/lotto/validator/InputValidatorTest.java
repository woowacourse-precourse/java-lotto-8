package lotto.validator;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class InputValidatorTest {

    @DisplayName("구입 금액 유효성 검사 - 실패")
    @ParameterizedTest
    @ValueSource(strings = {
            "abc",     // 숫자가 아님
                       // -> `trim`을 적용했으므로 " 1000"은 "1000"이 되어 통과해야 함. 
                       // " 1000 " -> "1000" (통과)
                       // "1 000" -> "1 000" (NumberFormatException)
            "1 000",   // 중간 공백
            "1400",    // 1000원 단위가 아님
            "0",       // 0보다 커야 함
            "-1000",   // 0보다 커야 함
            ""         // 빈 문자열
    })
    void validatePurchaseAmount_Failure(String input) {
        assertThatThrownBy(() -> InputValidator.validatePurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
    
    @DisplayName("구입 금액 유효성 검사 - 성공")
    @Test
    void validatePurchaseAmount_Success() {
        assertThatCode(() -> InputValidator.validatePurchaseAmount("8000"))
                .doesNotThrowAnyException();
        assertThatCode(() -> InputValidator.validatePurchaseAmount(" 7000 "))
                .doesNotThrowAnyException();
    }

    @DisplayName("당첨 번호 유효성 검사 - 실패")
    @ParameterizedTest
    @ValueSource(strings = {
            "1,2,3,4,5,6,", // 쉼표로 끝남
            "1,2,3,4,5",    // 6개가 아님
            "1,2,3,4,5,6,7",// 6개가 아님
            "1,2,3,4,5,abc",// 숫자가 아님
            "1,2,3,4,5, 5", // 공백 포함된 숫자 (trim으로 통과 -> 5가 되어 중복)
            "1,2,3,4,5,0",  // 1~45 범위 밖
            "1,2,3,4,5,46", // 1~45 범위 밖
            "1,2,3,4,5,5"   // 중복
    })
    void validateWinningNumbers_Failure(String input) {
        assertThatThrownBy(() -> InputValidator.validateWinningNumbers(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
    
    @DisplayName("당첨 번호 유효성 검사 - 성공 (공백 trim 포함)")
    @Test
    void validateWinningNumbers_Success() {
        assertThatCode(() -> InputValidator.validateWinningNumbers("1,2,3,4,5,6"))
                .doesNotThrowAnyException();
        assertThatCode(() -> InputValidator.validateWinningNumbers(" 1, 2, 3, 4, 5, 45 "))
                .doesNotThrowAnyException();
    }

    @DisplayName("보너스 번호 유효성 검사 - 실패")
    @ParameterizedTest
    @ValueSource(strings = {"abc", "0", "46", " 1 2"})
    void validateBonusNumber_Failure(String input) {
        assertThatThrownBy(() -> InputValidator.validateBonusNumber(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
    
    @DisplayName("보너스 번호 유효성 검사 - 성공 (공백 trim 포함)")
    @ParameterizedTest
    @ValueSource(strings = {"1", "45", " 7 "})
    void validateBonusNumber_Success(String input) {
        assertThatCode(() -> InputValidator.validateBonusNumber(input))
                .doesNotThrowAnyException();
    }
}