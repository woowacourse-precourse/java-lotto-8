package lotto.validator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class InputValidatorTest {

    @Test
    void 구입_금액_검증_성공() {
        int amount = InputValidator.validatePurchaseAmount("8000");

        assertThat(amount).isEqualTo(8000);
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "1.5", "-1000"})
    void 구입_금액이_숫자가_아니면_예외_발생(String input) {
        assertThatThrownBy(() -> InputValidator.validatePurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 구입_금액이_1000원_단위가_아니면_예외_발생() {
        assertThatThrownBy(() -> InputValidator.validatePurchaseAmount("1500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1,000원 단위");
    }

    @Test
    void 당첨_번호_검증_성공() {
        List<Integer> numbers = InputValidator.validateWinningNumbers("1,2,3,4,5,6");

        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    void 당첨_번호가_6개가_아니면_예외_발생() {
        assertThatThrownBy(() -> InputValidator.validateWinningNumbers("1,2,3,4,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("6개");
    }

    @Test
    void 당첨_번호에_중복이_있으면_예외_발생() {
        assertThatThrownBy(() -> InputValidator.validateWinningNumbers("1,2,3,4,5,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복");
    }

    @Test
    void 당첨_번호가_범위를_벗어나면_예외_발생() {
        assertThatThrownBy(() -> InputValidator.validateWinningNumbers("1,2,3,4,5,46"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1부터 45");
    }

    @Test
    void 당첨_번호가_숫자가_아니면_예외_발생() {
        assertThatThrownBy(() -> InputValidator.validateWinningNumbers("1,2,3,4,5,a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 보너스_번호_검증_성공() {
        int bonusNumber = InputValidator.validateBonusNumber("7");

        assertThat(bonusNumber).isEqualTo(7);
    }

    @Test
    void 보너스_번호가_범위를_벗어나면_예외_발생() {
        assertThatThrownBy(() -> InputValidator.validateBonusNumber("46"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1부터 45");
    }

    @Test
    void 보너스_번호가_숫자가_아니면_예외_발생() {
        assertThatThrownBy(() -> InputValidator.validateBonusNumber("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}