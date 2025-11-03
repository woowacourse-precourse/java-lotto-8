package lotto;

import lotto.util.Parser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class ParserTest {

    // parseValidatedInt 테스트
    @DisplayName("공백 또는 빈 문자열이면 예외 발생")
    @ParameterizedTest
    @ValueSource(strings = {"", "   "})
    void 공백_빈문자열_예외(String input) {
        assertThatThrownBy(() -> Parser.parseValidatedInt(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자만 입력할 수 있습니다.");
    }

    @DisplayName("정수가 아닌 문자열이면 예외 발생 (문자, 특수기호)")
    @ParameterizedTest
    @ValueSource(strings = {"a", "1a", "a1", "3,5", "#", "1-2"})
    void 숫자아님_예외(String input) {
        assertThatThrownBy(() -> Parser.parseValidatedInt(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자만 입력할 수 있습니다.");
    }

    @DisplayName("실수 입력 시 예외 발생")
    @ParameterizedTest
    @ValueSource(strings = {"3.14", "10.0"})
    void 실수_입력_예외(String input) {
        assertThatThrownBy(() -> Parser.parseValidatedInt(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("정수만 입력할 수 있습니다.");
    }

    @DisplayName("정상 정수 입력 시 파싱 성공")
    @ParameterizedTest
    @ValueSource(strings = {"0", "1", "42", "  123  "})
    void 정상_정수_입력(String input) {
        int result = Parser.parseValidatedInt(input);
        assertThat(result).isEqualTo(Integer.parseInt(input.trim()));
    }


    // parseToIntList 테스트
    @DisplayName("문자열 리스트를 정수 리스트로 변환")
    @Test
    void 문자열리스트를_정수리스트로_변환() {
        List<String> inputs = List.of("1", " 2", "3 ", " 4 ");
        List<Integer> result = Parser.parseToIntList(inputs);
        assertThat(result).containsExactly(1, 2, 3, 4);
    }

    @DisplayName("빈 문자열은 필터링되고 정수만 변환됨")
    @Test
    void 빈문자열_필터링() {
        List<String> inputs = List.of("1", " ", "2", "", "3");
        List<Integer> result = Parser.parseToIntList(inputs);
        assertThat(result).containsExactly(1, 2, 3);
    }

    @DisplayName("리스트에 숫자 외 값이 있으면 예외 발생")
    @Test
    void 숫자외_값_예외() {
        List<String> inputs = List.of("1", "a", "3");
        assertThatThrownBy(() -> Parser.parseToIntList(inputs))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자만 입력할 수 있습니다.");
    }
}