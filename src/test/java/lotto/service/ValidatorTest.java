package lotto.service;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import lotto.constants.ErrorMessage;
import lotto.domain.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class ValidatorTest {

    @DisplayName("구입 금액이 숫자가 아니면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"abc", "1000a", ""})
    void validatePurchaseAmountNotNumber(String input) {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.NOT_NUMBER.getMessage());
    }

    @Test
    @DisplayName("구입 금액이 1000원 단위가 아니면 예외가 발생한다.")
    void validatePurchaseAmountInvalidUnit() {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount("1500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.PURCHASE_AMOUNT_INVALID_UNIT.format(1000));
    }

    @Test
    @DisplayName("구입 금액이 0 이하면 예외가 발생한다.")
    void validatePurchaseAmountNotPositive() {
        assertThatThrownBy(() -> Validator.validatePurchaseAmount("0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.PURCHASE_AMOUNT_NEGATIVE.getMessage());
    }

    @Test
    @DisplayName("당첨 번호 입력 형식이 쉼표 구분 6개가 아니면 예외가 발생한다.")
    void validateWinningNumbersInvalidFormat() {
        assertThatThrownBy(() -> Validator.validateWinningNumbers("1,2,3,4,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.WINNING_NUMBER_INVALID_FORMAT.format(6));
    }

    @Test
    @DisplayName("당첨 번호 중 숫자가 아닌 값이 있으면 예외가 발생한다.")
    void validateWinningNumbersNotNumber() {
        assertThatThrownBy(() -> Validator.validateWinningNumbers("1,2,3,4,5,a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.NOT_NUMBER.getMessage());
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    void validateBonusNumberDuplicated() {
        // given
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        String bonusInput = "6";

        // when & then
        assertThatThrownBy(() -> Validator.validateBonusNumber(bonusInput, winningLotto))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.BONUS_NUMBER_DUPLICATED.getMessage());
    }

}