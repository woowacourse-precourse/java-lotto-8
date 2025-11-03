package exception;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import model.Validator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("Validator.validateInvestMoney - 구입 금액 검증")
class ValidatorInvestMoneyTest {
    @DisplayName("잘못된 입력 검증 테스트")
    @ParameterizedTest
    @ValueSource(strings = { "1,000", "abc", "10 00", "  ", "" })
    void 잘못된_입력_검증_테스트(String input) {
        assertThatThrownBy(() -> Validator.validateInvestMoney(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("1000원 미만 금액 검증 테스트")
    @ParameterizedTest
    @ValueSource(strings = { "1", "10", "999" })
    void 천원_미만_금액_검증_테스트(String input) {
        assertThatThrownBy(() -> Validator.validateInvestMoney(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("1000원 단위 검증 테스트")
    @ParameterizedTest
    @ValueSource(strings = { "1001", "1999", "2500" })
    void 천원_단위_검증_테스트(String input) {
        assertThatThrownBy(() -> Validator.validateInvestMoney(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    @DisplayName("범위 초과 검증 테스트")
    void 범위_초과_검증_테스트() {
        String input = String.valueOf(Integer.MAX_VALUE + 1000);
        assertThatThrownBy(() -> Validator.validateInvestMoney(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }


    @DisplayName("공백 입력 확인")
    @ParameterizedTest
    @CsvSource({
            "' 1000 '",
            "'   2000'",
            "'3000   '"
    })
    void trims_are_ok(String input) {
        assertThatCode(() -> Validator.validateInvestMoney(input))
                .doesNotThrowAnyException();
    }
}