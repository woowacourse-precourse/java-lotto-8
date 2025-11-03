package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningNumbersTest {

    @DisplayName("정상적인 당첨 번호로 생성된다")
    @Test
    void 정상적인_당첨_번호로_생성된다() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        new WinningNumbers(numbers);
    }

    @DisplayName("당첨 번호가 6개가 아니면 예외가 발생한다")
    @Test
    void 당첨_번호가_6개가_아니면_예외가_발생한다() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        assertThatThrownBy(() -> new WinningNumbers(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("당첨 번호가 1보다 작으면 예외가 발생한다")
    @Test
    void 당첨_번호가_1보다_작으면_예외가_발생한다() {
        List<Integer> numbers = Arrays.asList(0, 1, 2, 3, 4, 5);
        assertThatThrownBy(() -> new WinningNumbers(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("당첨 번호가 45보다 크면 예외가 발생한다")
    @Test
    void 당첨_번호가_45보다_크면_예외가_발생한다() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 46);
        assertThatThrownBy(() -> new WinningNumbers(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("당첨 번호에 중복이 있으면 예외가 발생한다")
    @Test
    void 당첨_번호에_중복이_있으면_예외가_발생한다() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 5);
        assertThatThrownBy(() -> new WinningNumbers(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}

