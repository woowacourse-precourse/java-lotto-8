package lotto.validation;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.*;

class WinningNumberValidatorTest {

    @DisplayName("당첨 번호가 6개가 아니면 예외 발생")
    @ParameterizedTest
    @MethodSource("invalidSizeWinningNumbers")
    void 당첨_번호_개수_예외(List<Integer> numbers) {
        assertThatThrownBy(() -> WinningNumberValidator.validateWinningNumbers(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    private static Stream<List<Integer>> invalidSizeWinningNumbers() {
        return Stream.of(
                List.of(1, 2, 3, 4, 5),          // 5개
                List.of(1, 2, 3, 4, 5, 6, 7)     // 7개
        );
    }

    @DisplayName("당첨 번호에 중복이 있으면 예외 발생")
    @ParameterizedTest
    @MethodSource("duplicatedWinningNumbers")
    void 당첨_번호_중복_예외(List<Integer> numbers) {
        assertThatThrownBy(() -> WinningNumberValidator.validateWinningNumbers(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    private static Stream<List<Integer>> duplicatedWinningNumbers() {
        return Stream.of(
                List.of(1, 2, 3, 4, 5, 5),
                List.of(7, 7, 8, 9, 10, 11)
        );
    }

    @DisplayName("당첨 번호가 1~45 범위를 벗어나면 예외 발생")
    @ParameterizedTest
    @MethodSource("outOfRangeWinningNumbers")
    void 당첨_번호_범위_예외(List<Integer> numbers) {
        assertThatThrownBy(() -> WinningNumberValidator.validateWinningNumbers(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    private static Stream<List<Integer>> outOfRangeWinningNumbers() {
        return Stream.of(
                List.of(0, 2, 3, 4, 5, 6),
                List.of(1, 2, 3, 4, 5, 46)
        );
    }

    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외 발생")
    @ParameterizedTest
    @ValueSource(ints = {0, 46, 100})
    void 보너스_번호_범위_예외(int bonus) {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        assertThatThrownBy(() -> WinningNumberValidator.validateBonusNumber(bonus, winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외 발생")
    @ParameterizedTest
    @ValueSource(ints = {1, 3, 6})
    void 보너스_번호_중복_예외(int bonus) {
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        assertThatThrownBy(() -> WinningNumberValidator.validateBonusNumber(bonus, winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @DisplayName("올바른 당첨 번호와 보너스 번호 입력 시 예외 없음")
    @ParameterizedTest
    @MethodSource("validWinningNumbers")
    void 올바른_입력_검증(List<Integer> winningNumbers) {
        assertThatCode(() -> WinningNumberValidator.validateWinningNumbers(winningNumbers))
                .doesNotThrowAnyException();

        assertThatCode(() -> WinningNumberValidator.validateBonusNumber(7, winningNumbers))
                .doesNotThrowAnyException();
    }

    private static Stream<List<Integer>> validWinningNumbers() {
        return Stream.of(
                List.of(1, 2, 3, 4, 5, 6),
                List.of(10, 20, 25, 30, 35, 40)
        );
    }
}
