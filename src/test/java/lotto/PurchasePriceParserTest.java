package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.model.parser.PurchasePriceParser;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PurchasePriceParserTest {

    @Test
    void 정상적인_입력에_대한_테스트() {
        String input = "10000";

        assertThat(PurchasePriceParser.parse(input))
                .isEqualTo(10000);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "A", "AA", "1000D", "W1000", " "})
    void 숫자가_아닌_입력은_예외가_발생한다(String input) {
        assertThatThrownBy(() -> PurchasePriceParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"-1000", "-10", "0", "10", "100", "999"})
    void 천_미만의_입력은_예외가_발생한다(String input) {
        assertThatThrownBy(() -> PurchasePriceParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"1001", "1100", "1500", "2010", "10001", "900900"})
    void 천_단위가_아닌_입력은_예외가_발생한다(String input) {
        assertThatThrownBy(() -> PurchasePriceParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
