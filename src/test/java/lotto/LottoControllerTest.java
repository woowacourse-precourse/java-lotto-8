package lotto;

import lotto.validator.LottoValidator;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoControllerTest {

    @Test
    void 금액_음수_예외() {
        assertThatThrownBy(() -> LottoValidator.validateAmount("-1000"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 금액_1000단위_아님_예외() {
        assertThatThrownBy(() -> LottoValidator.validateAmount("1500"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 당첨번호_6개_아님_예외() {
        assertThatThrownBy(() -> LottoValidator.validateWinningNumbers("1,2,3,4,5"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 당첨번호_범위_벗어남_예외() {
        assertThatThrownBy(() -> LottoValidator.validateWinningNumbers("0,2,3,4,5,6"))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> LottoValidator.validateWinningNumbers("1,2,3,4,5,46"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 보너스번호_중복_또는_범위_예외() {
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);

        assertThatThrownBy(() -> LottoValidator.validateBonusNumber("6", winning))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> LottoValidator.validateBonusNumber("0", winning))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> LottoValidator.validateBonusNumber("46", winning))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
