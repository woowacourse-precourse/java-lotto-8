package study;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;

public class StringTest {

    @DisplayName("\"1,2\"을 , 로 split 했을 때 1과 2로 잘 분리되는지 확인")
    @Test
    void splitWithDelimiter() {
        String input = "1,2";
        String[] result = input.split(",");

        assertThat(result).contains("1");
        assertThat(result).containsExactly("1", "2");
    }

    @DisplayName("split() 메소드로 문자열을 분리하는 테스트")
    @Test
    void splitOneLengthString() {
        String input = "1";
        String[] result = input.split(",");

        assertThat(result).contains("1");
    }

    @DisplayName("\"(1,2)\"을 substring으로 ()을 제거하고 \"1,2\"를 반환")
    @Test
    void substringTest() {
        String input = "(1,2)";
        String subInput = input.substring(1, 4);

        assertThat(subInput).isEqualTo("1,2");
    }

    @DisplayName("charAt() 메소드로 특정 위치의 문자 가져오는 테스트")
    @Test
    void charAtTest(){
        String input = "abc";
        char inputAt = input.charAt(2);
        assertThat(inputAt).isEqualTo('c');
    }

    @DisplayName("위치 값을 벗어나면 StringIndexOutOfBoundsException이 발생")
    @Test
    void charAtIndexOutOfBoundsTest() {
        String input = "abc";
        assertThatThrownBy(() -> {
            input.charAt(4);
        }).isInstanceOf(IndexOutOfBoundsException.class)
                .hasMessageContaining("Index 4 out of bounds for length 3");
    }
}
