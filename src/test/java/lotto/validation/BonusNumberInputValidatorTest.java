package lotto.validation;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class BonusNumberInputValidatorTest {

    private final BonusNumberInputValidator inputValidator = new BonusNumberInputValidator();

    // 예외 케이스
    @Test
    @DisplayName("보너스 번호 입력에 null이 들어오면 예외가 발생한다.")
    void bonusNumberInput_null_throwsException() {
        // when & then
        assertThatThrownBy(() -> inputValidator.validate(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("보너스 번호 입력에 빈 문자열이 들어오면 예외가 발생한다.")
    void bonusNumberInput_empty_throwsException() {
        assertThatThrownBy(() -> inputValidator.validate(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {" ", "  ", "   ", "\t", "\n"})
    @DisplayName("보너스 번호 입력에 공백만 있는 문자열이 들어오면 예외가 발생한다.")
    void bonusNumberInput_blank_throwsException(String numbersInput) {
        assertThatThrownBy(() -> inputValidator.validate(numbersInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {" 1", "3 ", " 5 ", "7  ", "\t21"})
    @DisplayName("보너스 번호 입력에 앞뒤에 공백이 포함된 숫자가 들어오면 예외가 발생한다.")
    void bonusNumberInput_containsSpace_throwsException(String numbersInput) {
        assertThatThrownBy(() -> inputValidator.validate(numbersInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"4,", "a21", "37b", "3.1", "36.5"})
    @DisplayName("보너스 번호 입력에 숫자가 아닌 값이 들어오면 예외가 발생한다.")
    void bonusNumberInput_notNumber_throwsException(String numbersInput) {
        assertThatThrownBy(() -> inputValidator.validate(numbersInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1000", "-1", "-5000", "-2147483648"})
    @DisplayName("보너스 번호 입력에 1 미만의 값이 들어오면 예외가 발생한다.")
    void bonusNumberInput_lessThanZero_throwsException(String numbersInput) {
        assertThatThrownBy(() -> inputValidator.validate(numbersInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"47", "344", "2123", "88", "489"})
    @DisplayName("보너스 번호 입력에 1 이상 45 이하가 아닌 값이 들어오면 예외가 발생한다.")
    void bonusNumberInput_outOfRangeOneToFortyFive_throwsException(String numbersInput) {
        assertThatThrownBy(() -> inputValidator.validate(numbersInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // 정상 케이스
    @ParameterizedTest
    @ValueSource(strings = {"1", "21", "35", "41", "45"})
    @DisplayName("로또 번호 입력에 1 이상 45 이하의 값만 있으면 통과된다")
    void bonusNumberInput_inRangeOneToFortyFive_passes(String numbersInput) {
        assertThatCode(() -> inputValidator.validate(numbersInput))
                .doesNotThrowAnyException();
    }

}
