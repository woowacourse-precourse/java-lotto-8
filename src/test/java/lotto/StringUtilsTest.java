package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.util.StringUtils;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class StringUtilsTest {

    @DisplayName("정수 파싱 테스트")
    @Test
    void toIntTest() {
        assertThat(StringUtils.toInt("123")).isEqualTo(123);
        assertThat(StringUtils.toInt("  45 ")).isEqualTo(45);
    }

    @DisplayName("정수 파싱 예외 테스트")
    @Test
    void toIntTExceptionTest() {
        assertThatThrownBy(() -> StringUtils.toInt("abc"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("숫자 파싱 테스트")
    @Test
    void toIntListTest() {
        List<Integer> result = StringUtils.toIntList("1,2,3,4,5,6");
        assertThat(result).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("6개 아닐시 예외 테스트")
    @Test
    void toIntListCountExceptionTest() {
        assertThatThrownBy(() -> StringUtils.toIntList("1,2,3,4,5"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> StringUtils.toIntList("1,2,3,4,5,6,7"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("숫자 아닐시 예외 테스트.")
    @Test
    void toIntListNotNumberExceptionTest() {
        assertThatThrownBy(() -> StringUtils.toIntList("1,2,3,4,5,a"))
                .isInstanceOf(IllegalArgumentException.class);
    }



}
