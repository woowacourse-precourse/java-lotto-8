package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

class BonusNumberTest {
    private final WinningNumbers winningNumbers = WinningNumbers.from(List.of(1, 2, 3, 4, 5, 6));

    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외가 발생한다")
    @Test
    void throwExceptionWhenNumberOutOfRange() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> BonusNumber.from(0, winningNumbers))
                .withMessage("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");

        assertThatIllegalArgumentException()
                .isThrownBy(() -> BonusNumber.from(46, winningNumbers))
                .withMessage("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");

        assertThatIllegalArgumentException()
                .isThrownBy(() -> BonusNumber.from(-1, winningNumbers))
                .withMessage("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다")
    @Test
    void throwExceptionWhenDuplicate() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> BonusNumber.from(1, winningNumbers))
                .withMessage("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");

        assertThatIllegalArgumentException()
                .isThrownBy(() -> BonusNumber.from(6, winningNumbers))
                .withMessage("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }
}
