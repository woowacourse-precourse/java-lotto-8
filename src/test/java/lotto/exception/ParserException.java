package lotto.exception;

import lotto.support.Parser;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

public class ParserException {

    @Test
    void 당첨번호에_숫자가_아니면_예외_발생() {
        String input = "1, 2, 3, a, 5, 6";

        assertThatThrownBy(() -> Parser.parseWinningNumbers(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 당첨 번호는 숫자로 입력해야 합니다.");
    }

    @Test
    void 보너스번호가_숫자가_아니면_예외_발생() {
        String input = "a";

        assertThatThrownBy(() -> Parser.parseBonusNumber(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 보너스 번호는 숫자로 입력해야 합니다.");
    }

    @Test
    void 정상적인_당첨번호_파싱() {
        String input = "1, 2, 3, 4, 5, 6";
        List<Integer> numbers = Parser.parseWinningNumbers(input);

        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    void 정상적인_보너스번호_파싱() {
        String input = "7";
        int bonus = Parser.parseBonusNumber(input);

        assertThat(bonus).isEqualTo(7);
    }
}
