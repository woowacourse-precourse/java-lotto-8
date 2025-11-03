package lotto.validator;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class UserInputValidatorTest {
    @DisplayName("금액이 1000으로 나누어 떨어지지 않으면 예외가 발생한다.")
    @Test
    void 금액_1000원_나누어_떨어지지_않음_예외_테스트() {
        assertThatThrownBy(() -> UserInputValidator.validatePurchaseMoney(5600))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호가 숫자 6개가 ,로 구분된 형태가 아니면 예외가 발생한다.")
    @Test
    void 당첨_번호_형식_예외_테스트() {
        assertThatThrownBy(() -> UserInputValidator.validateWinningUserInput("1,2,3,4:5,6"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호가 1부터 45사이가 아닌 숫자가 포함되면 예외가 발생한다.")
    @Test
    void 당첨_번호_숫자_크기_예외_테스트() {
        assertThatThrownBy(() -> UserInputValidator.validateWinningUserInput("1,2,3,4,51,4"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호에 중복된 숫자가 있을 경우 예외가 발생한다.")
    @Test
    void 당첨_번호_중복_예외_테스트() {
        assertThatThrownBy(() -> UserInputValidator.validateWinningUserInput("1,2,3,4,5,4"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 숫자가 1부터 45사이가 아닌 숫자이면 예외가 발생한다.")
    @Test
    void 보너스_번호_숫자_크기_예외_테스트() {
        assertThatThrownBy(() -> UserInputValidator.validateBonusWinningNumber(47))
                .isInstanceOf(IllegalArgumentException.class);
    }
}