package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

class WinningNumbersTest {
    @DisplayName("당첨 번호 입력이 6개가 아니면 예외가 발생한다")
    @Test
    void throwExceptionWhenCountIsNotSix() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> WinningNumbers.from(List.of(1, 2, 3, 4, 5)))
                .withMessage("[ERROR] 당첨 번호는 6개여야 합니다.");

        assertThatIllegalArgumentException()
                .isThrownBy(() -> WinningNumbers.from(List.of(1, 2, 3, 4, 5, 6, 7)))
                .withMessage("[ERROR] 당첨 번호는 6개여야 합니다.");
    }

    @DisplayName("당첨 번호가 1~45 범위를 벗어나면 예외가 발생한다")
    @Test
    void throwExceptionWhenNumberOutOfRange() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> WinningNumbers.from(List.of(0, 1, 2, 3, 4, 5)))
                .withMessage("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");

        assertThatIllegalArgumentException()
                .isThrownBy(() -> WinningNumbers.from(List.of(1, 2, 3, 4, 5, 46)))
                .withMessage("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");

        assertThatIllegalArgumentException()
                .isThrownBy(() -> WinningNumbers.from(List.of(1, 2, 3, 4, 5, -1)))
                .withMessage("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("당첨 번호에 중복이 존재하는 경우 예외가 발생한다")
    @Test
    void throwExceptionWhenDuplicate() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> WinningNumbers.from(List.of(1, 2, 3, 4, 5, 5)))
                .withMessage("[ERROR] 당첨 번호는 중복될 수 없습니다.");
    }
}
