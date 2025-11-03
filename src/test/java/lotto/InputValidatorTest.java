package lotto.util;

import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class InputValidatorTest {

    @Test
    @DisplayName("구입_금액이_1000원_미만이면_예외가_발생한다")
    void validateInputAmountTooSmall() {
        assertThatThrownBy(() -> InputValidator.validateInputAmount(500))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("구입_금액이_1000원_단위가_아니면_예외가_발생한다")
    void validateInputAmountNotMultipleOfThousand() {
        assertThatThrownBy(() -> InputValidator.validateInputAmount(1500))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("당첨_번호가_6개가_아니면_예외가_발생한다")
    void validateWinningNumbersSize() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        assertThatThrownBy(() -> InputValidator.validateWinningNumbers(numbers))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("당첨_번호가_1~45_범위를_벗어나면_예외가_발생한다")
    void validateWinningNumbersRange() {
        List<Integer> numbers = List.of(0, 2, 3, 4, 5, 6);

        assertThatThrownBy(() -> InputValidator.validateWinningNumbers(numbers))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("당첨_번호에_중복이_있으면_예외가_발생한다")
    void validateWinningNumbersDuplicate() {
        List<Integer> numbers = List.of(1, 1, 3, 4, 5, 6);

        assertThatThrownBy(() -> InputValidator.validateWinningNumbers(numbers))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("보너스_번호가_당첨_번호와_중복되면_예외가_발생한다")
    void validateBonusNumberDuplicateWithWinning() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThatThrownBy(() -> InputValidator.validateBonusNumber(3, winningLotto))
                .isInstanceOf(IllegalArgumentException.class);
    }
}