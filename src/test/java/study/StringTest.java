package study;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class StringTest {
    @Test
    @DisplayName("\"1,2\" -> 콤마로 split하면 \"1\", \2\"가 반환된다")
    void splitTwoNumber() {
        // when
        String[] result = "1,2".split(",");

        //then
        assertThat(result).containsExactly("1", "2");
    }

    @Test
    @DisplayName("\"1\" -> 콤마로 split하면 \"1\" 하나만 반환된다")
    void splitOneNumber() {
        // when
        String[] result = "1".split(",");

        //then
        assertThat(result).contains("1");
        assertThat(result).containsExactly("1");
    }
}
