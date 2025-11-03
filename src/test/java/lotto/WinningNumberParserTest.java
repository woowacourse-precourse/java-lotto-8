package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class WinningNumberParserTest {
    private final WinningNumberParser parser = new WinningNumberParser();

    @Test
    void 정상_입력이면_6개의_정수_리스트를_반환한다() {
        List<Integer> result = parser.parseWinningNumber("1,2,3,4,5,6");
        assertThat(result).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    void 입력_숫자가_1과_45_사이라면_int로_반환한다() {
        int result = parser.parseBonusNumber("32");
        assertThat(result).isEqualTo(32);
    }

    @Test
    void null_값을_입력받으면_예외처리() {
        assertThatThrownBy(() -> parser.parseBonusNumber(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @ParameterizedTest
    @ValueSource(strings = {"2a", "2,", "3_0"})
    void 숫자가_아닌_값이_섞인_경우_예외_출력(String input) {
        assertThatThrownBy(() -> parser.parseBonusNumber(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @ParameterizedTest
    @ValueSource(strings = {"-1", "1943", "94"})
    void 입력_숫자가_1과_45_사이가_아닌_경우_예외_출력(String input) {
        assertThatThrownBy(() -> parser.parseBonusNumber(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}
