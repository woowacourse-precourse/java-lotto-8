package lotto.validation;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatNoException;

class ValidatorTest {

    private final Validator validator = new Validator();

    @Test
    @DisplayName("구입 금액이 1000원 단위가 아니면 예외 발생")
    void invalidAmountNotDivisibleBy1000() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> validator.validatePurchaseAmount("1500"))
                .withMessageContaining("1,000원 단위");
    }

    @Test
    @DisplayName("정상 금액 입력은 예외 발생하지 않음")
    void validAmount() {
        assertThatNoException()
                .isThrownBy(() -> validator.validatePurchaseAmount("8000"));
    }

    @Test
    @DisplayName("당첨 번호가 6개가 아니면 예외 발생")
    void invalidWinningNumbersSize() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> validator.validateWinningNumbers(List.of(1, 2, 3, 4, 5)))
                .withMessageContaining("6개");
    }

    @Test
    @DisplayName("당첨 번호에 중복이 있으면 예외 발생")
    void duplicateWinningNumbers() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> validator.validateWinningNumbers(List.of(1, 2, 3, 3, 4, 5)))
                .withMessageContaining("중복");
    }

    @Test
    @DisplayName("보너스 번호가 범위를 벗어나면 예외 발생")
    void bonusOutOfRange() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> validator.validateBonusNumber(50, List.of(1, 2, 3, 4, 5, 6)))
                .withMessageContaining("보너스");
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외 발생")
    void bonusDuplicate() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> validator.validateBonusNumber(6, List.of(1, 2, 3, 4, 5, 6)))
                .withMessageContaining("중복");
    }
}
