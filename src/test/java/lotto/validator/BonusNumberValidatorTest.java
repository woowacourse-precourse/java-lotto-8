package lotto.validator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

public class BonusNumberValidatorTest {
    @Test
    void 정상적인_보너스_번호_검증() {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);

        int result = BonusNumberValidator.validate("7", winningNumbers);

        assertThat(result).isEqualTo(7);
    }

    @Test
    void 보너스_번호가_1보다_작은_경우_예외() {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);

        assertThatThrownBy(() -> BonusNumberValidator.validate("0", winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 보너스_번호가_45보다_큰_경우_예외() {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);

        assertThatThrownBy(() -> BonusNumberValidator.validate("46", winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 보너스_번호가_당첨_번호와_중복인_경우_예외() {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);

        assertThatThrownBy(() -> BonusNumberValidator.validate("6", winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 보너스_번호가_숫자가_아닌_경우_예외() {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);

        assertThatThrownBy(() -> BonusNumberValidator.validate("abc", winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}
