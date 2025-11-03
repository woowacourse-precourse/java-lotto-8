package lotto.Input;

import lotto.common.ErrorMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.*;

class BonusNumberStrategyTest {

    private final List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
    private BonusNumberStrategy bonusNumberStrategy;
    @BeforeEach
    void setUp() {
        bonusNumberStrategy= new BonusNumberStrategy(winningNumbers);
    }

    @Test
    void 사용자입력을_숫자로변환() {
        String input = "10";
        assertThat(bonusNumberStrategy.parseInput(input)).isEqualTo(10);
    }


    @Test
    void 사용자입력이_숫자형식아닐시_예외() {
        String input = "10d";

        assertThatThrownBy(() -> bonusNumberStrategy.parseInput(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_BONUS_NUMBER_FORMAT.getMessage());
    }

    @Test
    void 보너스번호가_당첨번호와_중복되었을경우_예외() {
        Integer bonusNumber = 1;

        assertThatThrownBy(() -> bonusNumberStrategy.validate(bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.BONUS_DUPLICATED.getMessage());
    }

    @Test
    void 보너스번호가_범위에서_벗어날경우_예외() {
        Integer bonusNumber = 100;

        assertThatThrownBy(() -> bonusNumberStrategy.validate(bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.BONUS_RANGE.getMessage());
    }


}