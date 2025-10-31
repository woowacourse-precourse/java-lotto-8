package lotto.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class StringUtilsTest {

    @Test
    void 기본_구분자로_분리() {
        List<String> result = StringUtils.split("1,2,3");

        assertThat(result).containsExactly("1", "2", "3");
    }

    @Test
    void 구분자로_분리() {
        List<String> result = StringUtils.split("1:2:3",":");

        assertThat(result).containsExactly("1", "2", "3");
    }
}