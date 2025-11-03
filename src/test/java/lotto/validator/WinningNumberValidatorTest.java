package lotto.validator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static lotto.enums.ErrorMessages.LOTTO_NUMBER_RANGE;
import static lotto.enums.ErrorMessages.WINNING_NUMBER_NOT_BLANK;
import static lotto.enums.ErrorMessages.WINNING_NUMBER_NOT_DUPLICATE;
import static lotto.enums.ErrorMessages.WINNING_NUMBER_NOT_INTEGER;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningNumberValidatorTest {

    @Test
    @DisplayName("[SUCCESS] 중복이 없으면 validateDuplicate 통과")
    void validateDuplicate_noDuplicate_success() {
        // given
        List<Integer> winningNums = List.of(1, 2, 3, 4, 5, 6);

        // when & then
        WinningNumberValidator.validateDuplicate(winningNums);
    }

    @Test
    @DisplayName("[ERROR] 중복이 있으면 WINNING_NUMBER_NOT_DUPLICATE 예외 발생")
    void validateDuplicate_hasDuplicate_throwsException() {
        // given
        List<Integer> winningNums = List.of(1, 2, 3, 3, 4, 5);

        // when & then
        assertThatThrownBy(() -> WinningNumberValidator.validateDuplicate(winningNums))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(WINNING_NUMBER_NOT_DUPLICATE.getMessage());
    }

    @Test
    @DisplayName("[SUCCESS] 공백이 없으면 validateBlank 통과")
    void validateBlank_noBlank_success() {
        // given
        String[] rawWinningNums = {"1", " 2", "3 "};

        // when & then
        WinningNumberValidator.validateBlank(rawWinningNums);
    }

    @Test
    @DisplayName("[ERROR] 공백 또는 빈 문자열이 있으면 WINNING_NUMBER_NOT_BLANK 예외 발생")
    void validateBlank_hasBlank_throwsException() {
        // given
        String[] rawWinningNums = {"1", " ", "3"};

        // when & then
        assertThatThrownBy(() -> WinningNumberValidator.validateBlank(rawWinningNums))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(WINNING_NUMBER_NOT_BLANK.getMessage());
    }

    @Test
    @DisplayName("[SUCCESS] validateNumber: 숫자 문자열 배열을 Integer 리스트로 변환")
    void validateNumber_success() {
        // given
        String[] rawWinningNums = {"1", " 2", "45 "};

        // when
        List<Integer> result = WinningNumberValidator.validateNumber(rawWinningNums);

        // then
        assertThat(result).containsExactly(1, 2, 45);
    }

    @Test
    @DisplayName("[ERROR] validateNumber: 숫자가 아닌 값이 포함되면 WINNING_NUMBER_NOT_INTEGER 예외")
    void validateNumber_notInteger_throwsException() {
        // given
        String[] rawWinningNums = {"1", "a", "3"};

        // when & then
        assertThatThrownBy(() -> WinningNumberValidator.validateNumber(rawWinningNums))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(WINNING_NUMBER_NOT_INTEGER.getMessage());
    }

    @Test
    @DisplayName("[SUCCESS] parseInt: 공백이 있어도 정상적으로 정수로 변환")
    void parseInt_success() {
        // given
        String input = " 10 ";

        // when
        Integer result = WinningNumberValidator.parseInt(input);

        // then
        assertThat(result).isEqualTo(10);
    }

    @ParameterizedTest
    @DisplayName("[ERROR] parseInt: 숫자가 아니면 WINNING_NUMBER_NOT_INTEGER 예외")
    @ValueSource(strings = {"a", "1a", " ", ""})
    void parseInt_notInteger_throwsException(String input) {
        // given & when & then
        assertThatThrownBy(() -> WinningNumberValidator.parseInt(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(WINNING_NUMBER_NOT_INTEGER.getMessage());
    }

    @Test
    @DisplayName("[SUCCESS] validateRanges: 모든 번호가 1~45 범위면 통과")
    void validateRanges_validRange_success() {
        // given
        List<Integer> winningNums = List.of(1, 10, 23, 30, 41, 45);

        // when & then
        WinningNumberValidator.validateRanges(winningNums);
    }

    @ParameterizedTest
    @DisplayName("[ERROR] validateRanges: 1~45 범위를 벗어나면 LOTTO_NUMBER_RANGE 예외")
    @ValueSource(ints = {0, 46, -1, 100})
    void validateRanges_outOfRange_throwsException(int invalidNumber) {
        // given
        List<Integer> winningNums = List.of(1, 2, 3, 4, 5, invalidNumber);

        // when & then
        assertThatThrownBy(() -> WinningNumberValidator.validateRanges(winningNums))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(LOTTO_NUMBER_RANGE.getMessage());
    }
}