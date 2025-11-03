package lotto.io;

import static org.assertj.core.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

class InputParserTest {
    private final InputParser p = new InputParser();

    @Test
    void 예산은_천원단위() {
        assertThatThrownBy(() -> p.parseBudget("1500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @Test
    void 당첨번호_6개_정상() {
        List<Integer> nums = p.parseMainNumbers("1,2,3,4,5,6");
        assertThat(nums).containsExactly(1,2,3,4,5,6);
    }
}
