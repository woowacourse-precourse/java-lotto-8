package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

public class WinningNumberParserTest {
    private final WinningNumberParser parser = new WinningNumberParser();

    @Test
    void 정상_입력이면_6개의_정수_리스트를_반환한다() {
        List<Integer> result = parser.parseWinningNumber("1,2,3,4,5,6");
        assertThat(result).containsExactly(1, 2, 3, 4, 5, 6);
    }
}
