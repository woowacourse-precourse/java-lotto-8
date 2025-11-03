package lotto.util;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class NumbersInputValidatorTest {

    @Test
    @DisplayName("숫자로만 이루어진 문자열이 주어지면 예외가 발생하지 않는다.")
    void validate_success_test() {

        String[] numbers = {"1", "2", "3", "4", "5", "6"};
        NumbersInputValidator.validate(numbers);
    }

    @Test
    @DisplayName("공백 문자열이 주어지면 예외가 발생한다.")
    void validate_blank_fail_test() {

        String[] numbers = {"", "1", "2"};
        assertThatThrownBy(() -> NumbersInputValidator.validate(numbers))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("공백이 포함된 문자열이 주어지면 예외가 발생한다.")
    void validate_trim_fail_test() {

        String[] numbers = {"3", "1 ", "2"};
        assertThatThrownBy(() -> NumbersInputValidator.validate(numbers))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("숫자로만 이루어지지 않은 문자열이 주어지면 예외가 발생한다.")
    void validate_pattern_fail_test() {

        String[] numbers = {"3a", "11!", "2"};
        assertThatThrownBy(() -> NumbersInputValidator.validate(numbers))
                .isInstanceOf(IllegalArgumentException.class);
    }
}