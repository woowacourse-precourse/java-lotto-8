package lotto.parser;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.domain.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class InputParserTest {

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "\t"})
    @DisplayName("빈 입력은 예외")
    void emptyInput(String s) {
        assertThatThrownBy(() -> InputParser.parseAmount(s))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "1,000", "10.5"})
    @DisplayName("숫자가 아니면 예외")
    void notNumber(String s) {
        assertThatThrownBy(() -> InputParser.parseAmount(s))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"-1000", "0", "500"})
    @DisplayName("금액은 양수이면서 1000 배수여야 한다")
    void amountRules(String s) {
        assertThatThrownBy(() -> InputParser.parseAmount(s))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("당첨 번호는 쉼표로 구분된 6개, 빈 토큰 검출(split(...,-1))")
    void winningNumbersParsing() {
        assertThatThrownBy(() -> InputParser.parseWinningNumbers("1,2,3,4,5"))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> InputParser.parseWinningNumbers("1,2,3,4,5,"))
                .isInstanceOf(IllegalArgumentException.class);

        List<Integer> nums = InputParser.parseWinningNumbers("1,2,3,4,5,6");
        assertThat(nums).hasSize(Lotto.LOTTO_SIZE);
    }

    @Test
    @DisplayName("보너스 번호 파싱")
    void bonusParsing() {
        assertThatThrownBy(() -> InputParser.parseBonusNumber("x"))
                .isInstanceOf(IllegalArgumentException.class);

        int b = InputParser.parseBonusNumber("7");
        assertThat(b).isEqualTo(7);
    }
}
