package lotto;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

public class InputParserTest {
    @Test
    void 구매_금액_값으로_숫자가_아닌_입력이_오면_예외가_발생한다() {
        String input = "천원";
        Assertions.assertThatThrownBy(() -> InputParser.parsePurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 보너스_번호로_숫자가_아닌_입력이_오면_예외가_발생한다() {
        String input = "사십오";
        Assertions.assertThatThrownBy(() -> InputParser.parseBonusNumber(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 구매_금액_값을_숫자로_변환시킨다() {
        String input = "1000";
        Assertions.assertThat(InputParser.parsePurchaseAmount(input)).isEqualTo(1000);
    }

    @Test
    void 보너스_번호를_숫자로_변환시킨다() {
        String input = "1";
        Assertions.assertThat(InputParser.parseBonusNumber(input)).isEqualTo(1);
    }

    @Test
    void 당첨_번호를_딜리미터로_쪼개_숫자로_반환한다() {
        String input = "1,3,5";
        Assertions.assertThat(InputParser.parseWinningNumber(input)).containsExactly(1, 3, 5);
    }

    @Test
    void 당첨_번호로_숫자와_딜리미터를_제외한_값이_오면_예외가_발생한다() {
        String input = "1,3,four";
        Assertions.assertThatThrownBy(() -> InputParser.parseWinningNumber(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
