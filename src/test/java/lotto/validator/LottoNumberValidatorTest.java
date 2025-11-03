package lotto.validator;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

public class LottoNumberValidatorTest {
    @Test
    void 정상적인_로또_번호_검증() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        assertThatCode(() -> LottoNumberValidator.validate(numbers))
                .doesNotThrowAnyException();
    }

    @Test
    void 로또_번호가_6개가_아닌_경우_예외() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        assertThatThrownBy(() -> LottoNumberValidator.validate(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 로또_번호가_1보다_작은_경우_예외() {
        List<Integer> numbers = List.of(0, 1, 2, 3, 4, 5);

        assertThatThrownBy(() -> LottoNumberValidator.validate(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 로또_번호가_45보다_큰_경우_예외() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 46);

        assertThatThrownBy(() -> LottoNumberValidator.validate(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @Test
    void 로또_번호에_중복이_있는_경우_예외() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 5);

        assertThatThrownBy(() -> LottoNumberValidator.validate(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}
