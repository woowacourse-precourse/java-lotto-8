package study;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class StringTest {
    @Test
    @DisplayName("쉼표로 구분된 문자열을 split으로 분리한다")
    void split_쉼표로_구분된_문자열을_분리한다() {
        // given
        String input = "1,2";

        // when
        String[] result = input.split(",");

        // then
        assertThat(result).containsExactly("1", "2");
    }

    @Test
    @DisplayName("split시 구분자가 없으면 하나의 요소를 가진 배열을 반환한다")
    void split_구분자가_없으면_하나의_요소를_가진_배열을_반환한다() {
        // given
        String input = "1";

        // when
        String[] result = input.split(",");

        // then
        assertThat(result).contains("1");
    }

    @Test
    @DisplayName("substring으로 괄호를 제거하고 반환한다")
    void substring_괄호를_제거하고_반환한다() {
        // given
        String input = "(1,2)";

        // when
        String result = input.substring(1, input.length() - 1);

        // then
        assertThat(result).isEqualTo("1,2");
    }

    @Test
    @DisplayName("charAt으로 특정 위치의 문자를 가져온다")
    void charAt_특정_위치의_문자를_가져온다() {
        // given
        String input = "abc";

        // when
        char result1 = input.charAt(0);
        char result2 = input.charAt(1);
        char result3 = input.charAt(2);

        // then
        assertThat(result1).isEqualTo('a');
        assertThat(result2).isEqualTo('b');
        assertThat(result3).isEqualTo('c');
    }

    @Test
    @DisplayName("charAt 인덱스 범위를 벗어나면 StringIndexOutOfBoundsException이 발생한다")
    void charAt_인덱스_범위를_벗어나면_StringIndexOutOfBoundsException_발생() {
        // given
        String input = "abc";

        // when
        int index = input.length() + 1;

        // then
        assertThatThrownBy(
                () -> input.charAt(index)
        ).isInstanceOf(StringIndexOutOfBoundsException.class);
    }
}

