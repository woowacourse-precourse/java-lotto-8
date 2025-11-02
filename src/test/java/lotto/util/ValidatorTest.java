package lotto.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

public class ValidatorTest {
    
//  로또 구입 금액 유효성 검사 테스트  
    
    @Test
    @DisplayName("정상적인 숫자 입력값은 그대로 반환된다")
    void validNumberInput() {
        int result = Validator.validatePurchaseAmount("8000");
        assertThat(result).isEqualTo(8000);
    }

    @Test
    @DisplayName("소수 입력 시 예외가 발생한다")
    void decimalInputThrowsException() {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount("3.14"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessages.NOT_A_NUMBER);
    }

    @Test
    @DisplayName("음수 입력 시 예외가 발생한다")
    void negativeNumberThrowsException() {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount("-500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessages.NEGATIVE_NUMBER);
    }

    @Test
    @DisplayName("숫자가 아닌 문자가 포함된 입력 시 예외가 발생한다")
    void nonNumericInputThrowsException() {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount("1000j"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessages.NOT_A_NUMBER);
    }

    @Test
    @DisplayName("완전히 숫자가 아닌 입력 시 예외가 발생한다")
    void pureAlphabetInputThrowsException() {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessages.NOT_A_NUMBER);
    }

    @Test
    @DisplayName("공백 문자열 입력 시 예외가 발생한다")
    void blankInputThrowsException() {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount(" "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessages.NOT_A_NUMBER);
    }

    @Test
    @DisplayName("콤마가 포함된 숫자 입력(1,000)은 예외를 발생시킨다")
    void numberWithCommaThrowsException() {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount("1,000"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessages.NOT_A_NUMBER);
    }

    @Test
    @DisplayName("공백이 포함된 숫자 입력(1 000)은 예외를 발생시킨다")
    void numberWithSpaceThrowsException() {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount("1 000"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessages.NOT_A_NUMBER);
    }

    @DisplayName("정상적인 당첨 번호 입력 시 올바른 숫자 리스트를 반환한다.")
    @Test
    void 정상적인_당첨번호_입력() {
        List<Integer> result = Validator.validateWinningNumbers("1, 2, 3, 4, 5, 6");
        assertThat(result).containsExactly(1, 2, 3, 4, 5, 6);
    }


//  당첨 번호 유효성 검사 테스트
    
    @DisplayName("당첨 번호가 6개 미만이면 예외가 발생한다.")
    @Test
    void 당첨번호_6개미만_예외() {
        assertThatThrownBy(() -> Validator.validateWinningNumbers("1,2,3,4,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessages.INVALID_WINNING_NUMBERS);
    }

    @DisplayName("당첨 번호가 6개 초과이면 예외가 발생한다.")
    @Test
    void 당첨번호_6개초과_예외() {
        assertThatThrownBy(() -> Validator.validateWinningNumbers("1,2,3,4,5,6,7"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessages.INVALID_WINNING_NUMBERS);
    }

    @DisplayName("당첨 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 당첨번호_중복_예외() {
        assertThatThrownBy(() -> Validator.validateWinningNumbers("1,2,3,4,5,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessages.INVALID_WINNING_NUMBERS);
    }

    @DisplayName("당첨 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @Test
    void 당첨번호_범위_초과_예외() {
        assertThatThrownBy(() -> Validator.validateWinningNumbers("1,2,3,4,5,46"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessages.INVALID_WINNING_NUMBERS);
    }

    @DisplayName("당첨 번호에 숫자가 아닌 값이 포함되면 예외가 발생한다.")
    @Test
    void 당첨번호_비숫자값_예외() {
        assertThatThrownBy(() -> Validator.validateWinningNumbers("1,2,3,4,5,a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessages.NOT_A_NUMBER);
    }


//    보너스 번호 입력 유효성 검사 테스트

    @DisplayName("정상적인 보너스 번호 입력 시 숫자를 반환한다.")
    @Test
    void 정상적인_보너스번호_입력() {
        int bonus = Validator.validateBonusNumber("7", List.of(1, 2, 3, 4, 5, 6));
        assertThat(bonus).isEqualTo(7);
    }

    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @Test
    void 보너스번호_범위_초과_예외() {
        assertThatThrownBy(() -> Validator.validateBonusNumber("46", List.of(1, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessages.INVALID_BONUS_NUMBER);

        assertThatThrownBy(() -> Validator.validateBonusNumber("0", List.of(1, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessages.INVALID_BONUS_NUMBER);
    }

    @DisplayName("보너스 번호에 숫자가 아닌 값이 입력되면 예외가 발생한다.")
    @Test
    void 보너스번호_비숫자값_예외() {
        assertThatThrownBy(() -> Validator.validateBonusNumber("abc", List.of(1, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessages.NOT_A_NUMBER);
    }

    @DisplayName("보너스 번호에 여러 개의 숫자가 입력되면 예외가 발생한다.")
    @Test
    void 보너스번호_여러개입력_예외() {
        assertThatThrownBy(() -> Validator.validateBonusNumber("1,2,3", List.of(1, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessages.NOT_A_NUMBER);
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외 발생")
    @Test
    void 보너스번호_당첨번호_중복시_예외() {
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        assertThatThrownBy(() -> Validator.validateBonusNumber("5", winning))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Validator.ErrorMessages.DUPLICATED_BONUS_NUMBER);
    }
}
