package lotto;

import lotto.parser.MoneyParser;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MoneyParserTest {
    MoneyParser moneyParser = new MoneyParser();
    @Test
    void 로또_구입_금액이_정수가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> moneyParser.validateMoney("1.1"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_구입_금액이_정수가_아니면_예외가_발생한다2() {
        assertThatThrownBy(() -> moneyParser.validateMoney("string"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_구입_금액이_음수이면_예외가_발생한다() {
        assertThatThrownBy(() -> moneyParser.validateMoney("-4"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_구입_금액이_1000단위가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> moneyParser.validateMoney("1230"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
