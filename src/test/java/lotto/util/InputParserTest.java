package lotto.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

public class InputParserTest {
    @DisplayName("단일 정수 파싱")
    @Test
    void parseSingleInt() {
        int a = InputParser.getSingleInt("3000");
        assertThat(a).isEqualTo(3000);
    }

    @DisplayName("숫자로만 구성되지 않은 단일 입력")
    @Test
    void stringConsistsOfChar() {
        assertThatThrownBy(() -> {
            InputParser.getSingleInt("a");
        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 입력은 단일 숫자로만 이루어져있어야합니다.");
    }

    @DisplayName("쉼표로 구분된 정수들 파싱")
    @Test
    void parseMultiInt() {
        List<Integer> a = InputParser.getMultiInt("3,45");
        assertThat(a).isEqualTo(List.of(3, 45));
    }

    @DisplayName("쉼표와 숫자로만 구성되어 있지 않은 경우")
    @Test
    void inputNotOnlyDecimal() {
        assertThatThrownBy(() -> {
            InputParser.getMultiInt("a,3;2");
        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 입력은 숫자와 쉼표 구성만 허용합니다.");
    }

    @DisplayName("번호가 쉼표로 구분되지 않은 경우")
    @Test
    void invalidDelimiterUse() {
        assertThatThrownBy(() -> {
            InputParser.getMultiInt(",1,3,2,,5,");
        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 쉼표는 숫자 사이에 하나씩만 존재할 수 있습니다.");
    }

}
