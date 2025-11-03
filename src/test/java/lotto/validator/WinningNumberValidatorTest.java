package lotto.validator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

public class WinningNumberValidatorTest {
    @Test
    void 정상적인_당첨_번호_파싱_및_검증() {
        List<Integer> result = WinningNumberValidator.validate("1,2,3,4,5,6");

        assertThat(result).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    void 공백이_포함된_당첨_번호_파싱() {
        List<Integer> result = WinningNumberValidator.validate(" 1 , 2 , 3 , 4 , 5 , 6 ");

        assertThat(result).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    void 당첨_번호가_숫자가_아닌_경우_예외() {
        assertThatThrownBy(() -> WinningNumberValidator.validate("1,2,3,4,5,a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 당첨_번호가_6개가_아닌_경우_예외() {
        assertThatThrownBy(() -> WinningNumberValidator.validate("1,2,3,4,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 당첨_번호에_중복이_있는_경우_예외() {
        assertThatThrownBy(() -> WinningNumberValidator.validate("1,2,3,4,5,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 당첨_번호_범위_초과시_예외() {
        assertThatThrownBy(() -> WinningNumberValidator.validate("1,2,3,4,5,46"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}
