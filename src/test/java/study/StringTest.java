package study;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class StringTest {

    @Test
    void 구분자로_문자열_분리() {
        String input = "1,2";

        String[] result = input.split(",");

        assertThat(result).contains("1", "2");
        assertThat(result).containsExactly("1", "2");
    }

    @Test
    void substring_메서드로_특정_구간_반환() {
        String input = "(1,2)";

        String result = input.substring(1, 4);

        assertThat(result).isEqualTo("1,2");
    }

    @Test
    void chatAt_메서드로_특정_위치_문자_찾기() {
        String input = "abc";

        char element = input.charAt(0);

        assertThat(element).isEqualTo('a');
    }

    @Test
    @DisplayName("chatAt 메서드 사용 시 문자열 길이를 넘어서는 위치의 문자를 찾을 때 예외")
    void chatAt_메서드가_범위를_벗어나면_예외_발생() {
        String input = "abc";

        assertThatThrownBy(() -> input.charAt(3))
                .isInstanceOf(IndexOutOfBoundsException.class)
                .hasMessageContaining("Index 3 out of bounds for length 3");

        assertThatExceptionOfType(IndexOutOfBoundsException.class)
                .isThrownBy(() -> input.charAt(4))
                .withMessageMatching("Index 4 out of bounds for length 3");
    }
}
