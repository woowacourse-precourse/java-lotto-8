package lotto.io;

import static org.assertj.core.api.Assertions.*;

import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class InputParserParameterizedTest {

    private final InputParser p = new InputParser();

    static Stream<String> 잘못된_금액() {
        return Stream.of("0", "-1", "1500", "abc", "", "  ");
    }

    @DisplayName("구입 금액은 양의 정수이면서 1000원 단위가 아니면 예외")
    @ParameterizedTest
    @MethodSource("잘못된_금액")
    void budget_invalid(String s) {
        assertThatThrownBy(() -> p.parseBudget(s))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    static Stream<String> 잘못된_숫자CSV() {
        return Stream.of("1,2,3,4,5", "1,2,3,4,5,46", "1,2,3,4,5,5", "1,2,3,4,5,a");
    }

    @DisplayName("당첨 번호는 1~45 범위, 6개, 중복 없음이 아니면 예외")
    @ParameterizedTest
    @MethodSource("잘못된_숫자CSV")
    void mains_invalid(String s) {
        assertThatThrownBy(() -> p.parseMainNumbers(s))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }
}
