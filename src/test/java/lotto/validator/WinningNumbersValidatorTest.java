package lotto.validator;

import static lotto.common.TestConstants.ERROR_MESSAGE_PREFIX;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.domain.validator.WinningNumbersValidator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class WinningNumbersValidatorTest {

    @DisplayName("유효한_당첨_번호와_보너스_번호면_검증에_성공한다")
    @Test
    void 유효한_당첨_번호와_보너스_번호면_검증에_성공한다() {
        // given
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        // when & then
        assertThatCode(() -> WinningNumbersValidator.validate(winningNumbers, bonusNumber))
                .doesNotThrowAnyException();
    }

    @DisplayName("보너스_번호가_당첨_번호와_중복되면_예외가_발생한다")
    @Test
    void 보너스_번호가_당첨_번호와_중복되면_예외가_발생한다() {
        // given
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 6;

        // when & then
        assertThatThrownBy(() -> WinningNumbersValidator.validate(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ERROR_MESSAGE_PREFIX);
    }

    @DisplayName("보너스_번호가_1보다_작거나_45보다_크면_예외가_발생한다")
    @Test
    void 보너스_번호가_1보다_작거나_45보다_크면_예외가_발생한다() {
        // given
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 46;

        // when & then
        assertThatThrownBy(() -> WinningNumbersValidator.validate(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ERROR_MESSAGE_PREFIX);
    }
}
