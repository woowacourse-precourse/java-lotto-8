package lotto;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.util.NumberParser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class NumberParserTest {

    @DisplayName("로또 번호가 쉼표로 구분되지 않은 경우 예외가 발생한다.")
    @Test
    void 로또_번호가_쉼표로_구분되지_않은_경우_예외가_발생한다() {
        String input = "1:2,3,4,5,6";
        assertThatThrownBy(() -> NumberParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

}
