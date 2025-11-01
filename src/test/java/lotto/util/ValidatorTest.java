package lotto.util;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

public class ValidatorTest {

    @DisplayName("빈 문자열이나 null 값을 입력할 경우 예외를 발생시킨다.")
    @ParameterizedTest
    @NullAndEmptySource
    void validate_input_emptyOrNull(String input) {
        Assertions.assertThatThrownBy(() -> Validator.validatePurchaseMoney(input))
                .isInstanceOf(IllegalArgumentException.class);
        Assertions.assertThatThrownBy(() -> Validator.validateWinning(input))
                .isInstanceOf(IllegalArgumentException.class);
        Assertions.assertThatThrownBy(() -> Validator.validateBonus(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("숫자가 아닌 다른 값을 입력할 경우 예외를 발생시킨다.")
    @ParameterizedTest
    @ValueSource(strings = {",300", "?", "5000/", "\n"})
    void validate_invalidPattern(String input) {
        Assertions.assertThatThrownBy(() -> Validator.validatePurchaseMoney(input))
                .isInstanceOf(IllegalArgumentException.class);
        Assertions.assertThatThrownBy(() -> Validator.validateWinning(input))
                .isInstanceOf(IllegalArgumentException.class);
        Assertions.assertThatThrownBy(() -> Validator.validateBonus(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구입금액이 100,000원을 초과하면 예외를 발생시킨다.")
    @ParameterizedTest
    @ValueSource(strings = {"1000000", "1e20"})
    void validate_notOverMaximumAmount(String input) {
        Assertions.assertThatThrownBy(() -> Validator.validatePurchaseMoney(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구입금액이 1,000 단위가 아니면 예외를 발생시킨다.")
    @ParameterizedTest()
    @ValueSource(strings = {"300", "1001", "4500", "0"})
    void validate_isDividedByThousand(String input) {
        Assertions.assertThatThrownBy(() -> Validator.validatePurchaseMoney(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호의 입력 형식이 틀리면 예외를 발생시킨다.")
    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4;5", "1,2,", ".", ","})
    void validate_invalidCharacterAndPattern(String input) {
        Assertions.assertThatThrownBy(() -> Validator.validateWinning(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
