package study;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import org.junit.jupiter.api.Test;

public class StringTest {
    @Test
    void split_쉼표로_구분된_문자열을_분리한다() {
        // given
        String input = "1,2";

        // when
        String[] result = input.split(",");

        // then
        assertThat(result).containsExactly("1", "2");
    }

    @Test
    void split_구분자가_없으면_하나의_요소를_가진_배열을_반환한다() {
        // given
        String input = "1";

        // when
        String[] result = input.split(",");

        // then
        assertThat(result).contains("1");
    }

    @Test
    void substring_괄호를_제거하고_반환한다() {
        // given
        String input = "(1,2)";

        // when
        String result = input.substring(1, input.length()-1);

        // then
        assertThat(result).isEqualTo("1,2");
    }
}
