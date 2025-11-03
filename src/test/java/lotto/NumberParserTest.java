package lotto;

import lotto.validator.BusinessLogicValueValidator;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class NumberParserTest {
    @Test
    @DisplayName("숫자가 아닌 값을 구매 금액으로 입력한경우 예외가 발생해야한다.")
    void 숫자가_아닌_입력은_예외() {
        Assertions.assertThatThrownBy(() -> NumberParser.parseNumber("abc"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("정상입력은 제대로 파싱된다. (parseNumber)")
    void 정상입력_파싱() {
        Assertions.assertThatNoException().isThrownBy(() -> NumberParser.parseNumber("5"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"1.2.3","1,a,3"})
    @DisplayName("숫자가 아닌 값을 구매 금액으로 입력한경우 예외가 발생해야한다.")
    void 숫자가_아닌_입력은_예외(String input) {
        Assertions.assertThatThrownBy(() -> NumberParser.parseNumbers(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("정상 입력은 제대로 파싱된다. (parseNumbers)")
    void 정상입력_리스트_파싱() {
        Assertions.assertThatNoException().isThrownBy(() -> NumberParser.parseNumbers("1,2,3"));
    }
}
