package lotto;

import lotto.parser.BonusNumberParser;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
class BonusNumberParserTest {
    BonusNumberParser bonusNumberParser = new BonusNumberParser();

    @Test
    void 보너스_번호가_자연수가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> bonusNumberParser.validateBonusNumber("1.1"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 보너스_번호가_자연수가_아니면_예외가_발생한다2() {
        assertThatThrownBy(() -> bonusNumberParser.validateBonusNumber("string"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 보너스_번호가_자연수가_아니면_예외가_발생한다3() {
        assertThatThrownBy(() -> bonusNumberParser.validateBonusNumber("-3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 보너스_번호가_1부터_45_사이의_숫자가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> bonusNumberParser.validateBonusNumber("100"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
