package lotto.input;

import static lotto.exception.ErrorMessageConstants.ERROR_MESSAGE_PREFIX;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import lotto.util.IntegerParseUtils;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class IntegerParseUtilsTest {

    @Test
    @DisplayName("입력 문자열에 숫자외의 입력이 포함되어 있다면 IllegalArgumentException가 발생한다")
    void parseInt_invalid_input_test() {

        String input = "11a";

        assertThatThrownBy(() -> IntegerParseUtils.parseInt(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ERROR_MESSAGE_PREFIX);
    }

    @Test
    @DisplayName("입력 문자열이 숫자로 이루어져 있으나 Integer 범위가 아니라면 IllegalArgumentException이 발생한다")
    void parseInt_invalid_range_test() {

        String input = "214748364800000";

        assertThatThrownBy(() -> IntegerParseUtils.parseInt(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ERROR_MESSAGE_PREFIX);
    }

    @Test
    @DisplayName("입력 문자열이 Integer 범위의 숫자로만 이루어져 있다면 파싱에 성공한다.")
    void parseInt_success_test() {

        String input = "10000";

        int value = IntegerParseUtils.parseInt(input);

        assertThat(value).isEqualTo(10_000);
    }
}