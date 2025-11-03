package lotto;

import lotto.support.Parser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class ParserTest {
    @DisplayName("구입 금액이 숫자가 아니면 예외가 발생한다.")
    @Test
    void 구입_금액이_숫자가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> Parser.parseInt("abc"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨번호가 숫자가 아니면 예외가 발생한다.")
    @Test
    void 당첨번호가_숫자가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> Parser.parseWinningNums("abc"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스번호가 숫자가 아니면 예외가 발생한다.")
    @Test
    void 보너스번호가_숫자가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> Parser.parseWinningNums("abc"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
