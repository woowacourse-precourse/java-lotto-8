package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static lotto.enums.ErrorMessages.BONUS_NUMBER_NOT_DUPLICATE;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningNumberTest {

    @Test
    @DisplayName("[SUCCESS] bonus 번호가 당첨 번호와 중복되지 않으면 WinningNumber가 생성된다")
    void winning_number_is_created_when_bonus_is_not_duplicated() {
        // given
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        // when
        WinningNumber winningNumber = new WinningNumber(winningNumbers, bonusNumber);

        // then
        assertThat(winningNumber.containsNumber(1)).isTrue();
        assertThat(winningNumber.containsNumber(7)).isFalse();
    }

    @Test
    @DisplayName("[ERROR] bonus 번호가 당첨 번호와 중복되면 예외가 발생한다")
    void exception_is_thrown_when_bonus_is_duplicated_with_winning_numbers() {
        // given
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int duplicatedBonusNumber = 3;

        // when & then
        assertThatThrownBy(() -> new WinningNumber(winningNumbers, duplicatedBonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(BONUS_NUMBER_NOT_DUPLICATE.getMessage());
    }

    @ParameterizedTest
    @DisplayName("[SUCCESS] containsNumber는 당첨 번호에 포함된 숫자에 대해 true를 반환한다")
    @ValueSource(ints = {1, 3, 6})
    void contains_number_returns_true_for_existing_winning_numbers(int number) {
        // given
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6), 7);

        // when
        boolean result = winningNumber.containsNumber(number);

        // then
        assertThat(result).isTrue();
    }

    @ParameterizedTest
    @DisplayName("[SUCCESS] containsNumber는 당첨 번호에 포함되지 않은 숫자에 대해 false를 반환한다")
    @ValueSource(ints = {7, 8, 9})
    void contains_number_returns_false_for_non_existing_winning_numbers(int number) {
        // given
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6), 10);

        // when
        boolean result = winningNumber.containsNumber(number);

        // then
        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("[SUCCESS] containsBonusNumber는 전달된 숫자 목록에 bonus 번호가 포함되면 true를 반환한다")
    void contains_bonus_number_returns_true_when_list_contains_bonus() {
        // given
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6), 7);
        List<Integer> numbers = List.of(0, 7, 9);

        // when
        boolean result = winningNumber.containsBonusNumber(numbers);

        // then
        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("[SUCCESS] containsBonusNumber는 전달된 숫자 목록에 bonus 번호가 없으면 false를 반환한다")
    void contains_bonus_number_returns_false_when_list_does_not_contain_bonus() {
        // given
        WinningNumber winningNumber = new WinningNumber(List.of(1, 2, 3, 4, 5, 6), 7);
        List<Integer> numbers = List.of(0, 8, 9);

        // when
        boolean result = winningNumber.containsBonusNumber(numbers);

        // then
        assertThat(result).isFalse();
    }
}