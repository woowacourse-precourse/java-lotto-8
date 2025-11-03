package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class MoneyParserTest {

    private final MoneyParser moneyParser = new MoneyParser();

    @Test
    void int_범위의_양의_정수이면서_1000_배수인_숫자_1개_입력시_int로_반환한다() {
        int result = moneyParser.parseMoney("4000");
        assertThat(result).isEqualTo(4000);
    }

    @Test
    void null_값을_입력받으면_예외처리() {
        assertThatThrownBy(() -> moneyParser.parseMoney(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @ParameterizedTest
    @ValueSource(strings = {"10a00", "1,000", "1_000"})
    void 숫자가_아닌_값이_섞인_경우_예외_출력(String input) {
        assertThatThrownBy(() -> moneyParser.parseMoney(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @ParameterizedTest
    @ValueSource(strings = {"-1", "1943", "94"})
    void 천의_배수의_양수가_아닌_경우_예외_출력(String input) {
        assertThatThrownBy(() -> moneyParser.parseMoney(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }


}
