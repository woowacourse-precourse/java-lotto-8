package lotto.model;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class ValidatorTest {

    private final Validator validator = new Validator();

    @DisplayName("구매금액 입력 예외 발생하는지 테스트")
    @ParameterizedTest
    @ValueSource(strings = {"abc", "500", "", "0"})
    void purchaseAmountExceptionalSituation(String input) {
        assertThatThrownBy(() ->validator.purchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
