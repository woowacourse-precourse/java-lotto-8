package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningNumbersTest {

    @DisplayName("당첨 번호 개수가 6개가 아니면 예외가 발생한다.")
    @Test
    void createWinningNumbersInvalidSize() {
        assertThatThrownBy(() -> new WinningNumbers("1,2,3,4,5", "7"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 당첨 번호는 6개여야 합니다.");
    }

    @DisplayName("당첨 번호에 중복이 있으면 예외가 발생한다.")
    @Test
    void createWinningNumbersWithDuplicated() {
        assertThatThrownBy(() -> new WinningNumbers("1,2,3,4,5,5", "7"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 당첨 번호는 중복될 수 없습니다.");
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void createWinningNumbersBonusDuplicated() {
        assertThatThrownBy(() -> new WinningNumbers("1,2,3,4,5,6", "6"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }

    @DisplayName("로또 번호 범위(1~45)를 벗어나면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5,46", "0,1,2,3,4,5"})
    void createWinningNumbersOutOfRange(String numbers) {
        assertThatThrownBy(() -> new WinningNumbers(numbers, "7"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @Test
    void createWinningNumbersBonusOutOfRange() {
        assertThatThrownBy(() -> new WinningNumbers("1,2,3,4,5,6", "46"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("당첨 번호 입력 형식이 잘못되면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5,a", "1 2 3 4 5 6"})
    void createWinningNumbersInvalidFormat(String numbers) {
        assertThatThrownBy(() -> new WinningNumbers(numbers, "7"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 당첨 번호 입력 형식이 잘못되었습니다.");
    }
}