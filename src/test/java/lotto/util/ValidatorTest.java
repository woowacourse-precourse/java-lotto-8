package lotto.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ValidatorTest {

    @DisplayName("실패: 구매 금액이 숫자가 아님")
    @Test
    void validatePurchaseAmountNotNumber() {
        assertThatThrownBy(() -> Validator.validatePurchageAmount("ABC"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("실패: 구매 금액이 1000보다 작음")
    @Test
    void validatePurchaseAmountMinimum() {
        assertThatThrownBy(() -> Validator.validatePurchageAmount("0"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("실패: 구매 금액이 1000원 단위가 아님")
    @Test
    void validatePurchaseAmountUnit() {
        assertThatThrownBy(() -> Validator.validatePurchageAmount("1500"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("성공: 구매 금액 유효성 검증 통과")
    @Test
    void validatePurchaseAmountSuccess() {
        assertThatCode(() -> Validator.validatePurchageAmount("3000"))
                .doesNotThrowAnyException();
    }

    @DisplayName("실패: 당첨 번호가 6개가 아님")
    @Test
    void validateWinningNumbersCount() {
        assertThatThrownBy(() -> Validator.validateWinningNumbers("1, 2, 3, 4, 5"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("실패: 당첨 번호에 숫자가 아닌 값이 포함되어 있음")
    @Test
    void validateWinningNumbersNotNumber() {
        assertThatThrownBy(() -> Validator.validateWinningNumbers("1, 2, 3, 4, 5, A"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("실패: 당첨 번호가 1~45 사이의 값이 아님")
    @Test
    void validateWinningNumbersRange() {
        assertThatThrownBy(() -> Validator.validateWinningNumbers("1, 2, 3, 4, 5, 46"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("성공: 당첨 번호 유효성 검증 통과")
    @Test
    void validateWinningNumbersSuccess() {
        assertThatCode(() -> Validator.validateWinningNumbers("1, 2, 3, 4, 5, 6"))
                .doesNotThrowAnyException();
    }

    @DisplayName("실패: 보너스 번호가 숫자가 아님")
    @Test
    void validateBonusNumbersNotNumber() {
        assertThatThrownBy(() -> Validator.validateBonusNumber("A"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("실패: 보너스 번호가 1~45 사이의 값이 아님")
    @Test
    void validateBonusNumbersRange() {
        assertThatThrownBy(() -> Validator.validateBonusNumber("46"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("성공: 보너스 번호 유효성 검증 통과")
    @Test
    void validateBonusNumbersSuccess() {
        assertThatCode(() -> Validator.validateBonusNumber("7"))
                .doesNotThrowAnyException();
    }
}
