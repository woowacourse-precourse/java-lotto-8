package lotto.model;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeEach;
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

    @DisplayName("당첨 번호 입력 예외 발생하는지 테스트")
    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5,1", "1,2,3", "a,b,c,1,2,3", "1,2,3,4,5,46"})
    void winningNumberExceptionalSituation(String input) {
        assertThatThrownBy(() ->validator.winningNumber(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
