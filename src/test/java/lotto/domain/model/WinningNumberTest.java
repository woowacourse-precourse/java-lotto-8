package lotto.domain.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.util.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WinningNumberTest {

    @DisplayName("당첨 번호 개수가 6개가 아니면 예외 발생")
    @Test
    void invalidWinningNumberCount() {
        List<Integer> invalid = List.of(1, 2, 3, 4, 5);

        assertThatThrownBy(() -> new WinningNumber(invalid, 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_WINNING_NUMBER_COUNT.getMessage());
    }

    @DisplayName("당첨 번호에 null이 들어오면 예외 발생")
    @Test
    void nullWinningNumbers() {
        assertThatThrownBy(() -> new WinningNumber(null, 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_WINNING_NUMBER_COUNT.getMessage());
    }

    @DisplayName("당첨 번호가 범위를 벗어나면 예외 발생")
    @Test
    void invalidWinningNumberRange() {
        List<Integer> invalid = List.of(0, 2, 3, 4, 5, 6);

        assertThatThrownBy(() -> new WinningNumber(invalid, 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_WINNING_NUMBER_OUT_OF_RANGE.getMessage());
    }

    @DisplayName("보너스 번호가 범위를 벗어나면 예외 발생")
    @Test
    void invalidBonusNumberRange() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        assertThatThrownBy(() -> new WinningNumber(numbers, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_WINNING_NUMBER_OUT_OF_RANGE.getMessage());

        assertThatThrownBy(() -> new WinningNumber(numbers, 46))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.INVALID_WINNING_NUMBER_OUT_OF_RANGE.getMessage());
    }

    @DisplayName("당첨 번호에 중복 값이 있으면 예외 발생")
    @Test
    void duplicateWinningNumbers() {
        List<Integer> duplicate = List.of(1, 2, 2, 3, 4, 5);

        assertThatThrownBy(() -> new WinningNumber(duplicate, 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.DUPLICATE_WINNING_NUMBER.getMessage());
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외 발생")
    @Test
    void bonusNumberDuplicatedWithWinningNumbers() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        assertThatThrownBy(() -> new WinningNumber(numbers, 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorMessage.DUPLICATE_BONUS_NUMBER.getMessage());
    }

    @DisplayName("당첨 번호는 정렬된 상태로 저장")
    @Test
    void winningNumbersSorted() {
        WinningNumber winningNumber = new WinningNumber(List.of(6, 3, 1, 4, 5, 2), 7);

        assertThat(winningNumber.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }
}
