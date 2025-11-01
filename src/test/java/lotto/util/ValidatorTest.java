package lotto.util;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;

public class ValidatorTest {

    @DisplayName("빈 문자열이나 null 값을 입력할 경우 예외를 발생시킨다.")
    @ParameterizedTest
    @NullAndEmptySource
    void validate_input_emptyOrNull(String input) {
        Assertions.assertThatThrownBy(() -> Validator.validatePurchaseMoney(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
