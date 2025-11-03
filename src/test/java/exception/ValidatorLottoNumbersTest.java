package exception;

import model.Validator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

class ValidatorLottoNumbersTest {
    @DisplayName("입력 형식 검증 테스트")
    @ParameterizedTest
    @ValueSource(strings = {
            "", "   ",                // 빈 입력
            "1,2,3,4,5",              // 5개
            "1,2,3,4,5,6,7",          // 7개
            "1;2;3;4;5;6",            // 구분자 오류
            "1,2,,4,5,6",             // 빈 토큰
            "1,2,3,4,5,6,"            // 끝 콤마
    })
    void 입력_형식_검증_테스트(String input) {
        assertThatThrownBy(() -> Validator.validateLottoNumbers(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("숫자 범위 검증 테스트")
    @ParameterizedTest
    @ValueSource(strings = {
            "0,2,3,4,5,6",            // 0 포함
            "1,2,3,4,5,46",           // 46 포함
            "01,2,3,4,5,6"            // 선행 0
    })
    void 숫자_범위_검증_테스트(String input) {
        assertThatThrownBy(() -> Validator.validateLottoNumbers(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    @DisplayName("중복 번호 테스트")
    void 중복_번호_테스트() {
        String input = "1,2,3,3,4,5";
        assertThatThrownBy(() -> Validator.validateLottoNumbers(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}