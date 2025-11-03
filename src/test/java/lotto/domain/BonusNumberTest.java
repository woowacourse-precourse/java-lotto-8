package lotto.domain;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
class BonusNumberTest {
    @ParameterizedTest
    @ValueSource(strings = {"1", "45"})
    void 보너스번호를_정상적으로_만든다(String rawInput) {
        BonusNumber bonusNumber = new BonusNumber(rawInput);
        assertThat(bonusNumber.getNumber()).isEqualTo(Integer.parseInt(rawInput));
    }

    @ParameterizedTest
    @NullAndEmptySource
    void 널이거나_빈_문자열로_보너스번호를_만들면_예외가_발생한다(String rawInput) {
        assertThatThrownBy(() -> new BonusNumber(rawInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage();
    }

    @ParameterizedTest
    @ValueSource(strings = {"a", "!", "1.5"})
    void 보너스번호가_정수가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> new BonusNumber("a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage();
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "46", "-1"})
    void 로또번호_범위를_벗어난_숫자로_보너스번호를_만들면_예외가_발생한다(String rawInput) {
        assertThatThrownBy(() -> new BonusNumber(rawInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage();
    }
}
