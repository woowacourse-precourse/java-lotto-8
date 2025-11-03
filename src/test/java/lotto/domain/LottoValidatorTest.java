package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoValidatorTest {

    @DisplayName("유효한 로또 번호를 검증한다")
    @Test
    void validateValidLottoNumbers() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        assertThatCode(() -> LottoValidator.validate(numbers))
            .doesNotThrowAnyException();
    }

    @DisplayName("로또 번호 개수가 6개가 아니면 예외가 발생한다")
    @Test
    void throwExceptionWhenSizeIsNotSix() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        assertThatThrownBy(() -> LottoValidator.validate(numbers))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("[ERROR]");
    }

    @DisplayName("로또 번호가 1~45 범위를 벗어나면 예외가 발생한다")
    @Test
    void throwExceptionWhenNumberOutOfRange() {
        List<Integer> numbers = List.of(0, 1, 2, 3, 4, 5);

        assertThatThrownBy(() -> LottoValidator.validate(numbers))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("[ERROR]");
    }

    @DisplayName("로또 번호에 중복이 있으면 예외가 발생한다")
    @Test
    void throwExceptionWhenNumbersDuplicate() {
        List<Integer> numbers = List.of(1, 1, 2, 3, 4, 5);

        assertThatThrownBy(() -> LottoValidator.validate(numbers))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("[ERROR]");
    }
}