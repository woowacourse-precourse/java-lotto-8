package lotto.util;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class ParserTest {

    @Test
    void parseInt_숫자만_허용() {
        assertThat(Parser.parseInt(" 123 ")).isEqualTo(123);
        assertThatThrownBy(() -> Parser.parseInt("12a3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
        assertThatThrownBy(() -> Parser.parseInt("   "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void parseNumbersCSV_정상_파싱() {
        List<Integer> nums = Parser.parseNumbersCSV(" 1, 2 ,3,4,5, 6 ");
        assertThat(nums).containsExactly(1,2,3,4,5,6);
    }

    @Test
    void parseNumbersCSV_빈토큰_예외() {
        assertThatThrownBy(() -> Parser.parseNumbersCSV("1,2,,4,5,6"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}
