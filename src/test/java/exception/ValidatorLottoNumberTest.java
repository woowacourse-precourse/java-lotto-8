package exception;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import model.Validator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class ValidatorLottoNumberTest {
    @DisplayName("단일 번호 검증 테스트")
    @ParameterizedTest(name = "[{index}] 숫자: {0}")
    @ValueSource(strings = { "0", "46", "01", "a", " ", "" })
    void 단일_번호_검증_테스트(String token) {
        assertThatThrownBy(() -> Validator.validateLottoNumber(token))
                .isInstanceOf(IllegalArgumentException.class)
                .satisfies(ex ->
                        assertThat(ex.getMessage())
                                .containsAnyOf("[ERROR]"));
    }
}