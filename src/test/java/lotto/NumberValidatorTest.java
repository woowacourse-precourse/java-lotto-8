package lotto;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.util.NumberValidator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class NumberValidatorTest {

    @DisplayName("보너스 번호가 당첨 번호와 중복될 경우 예외가 발생한다.")
    @Test
    void 보너스_번호가_당첨_번호와_중복될_경우_예외가_발생한다() {
        List<Integer> winningNumbers = List.of(1,2,3,4,5,6);
        int bonusNumber = 3;

        assertThatThrownBy(() -> NumberValidator.validateBonusNumber(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구입 금액이 1000원으로 나누어 떨어지지 않을 경우 예외가 발생한다")
    @Test
    void 구입_금액이_1000원으로_나누어_떨어지지_않을_경우_예외가_발생한다() {
        int charge = 14141;
        assertThatThrownBy(() -> NumberValidator.validateCharge(charge))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
