package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatNoException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoValidatorTest {

    // --- 1. 구입 금액 검증 테스트 ---

    @DisplayName("구입 금액이 숫자가 아니면 예외가 발생한다.")
    @Test
    void validatePurchaseAmount_NotNumeric() {
        assertThatThrownBy(() -> LottoValidator.validatePurchaseAmount("1000j"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입 금액은 숫자여야 합니다.");
    }

    @DisplayName("구입 금액이 1,000원 단위가 아니면 예외가 발생한다.")
    @Test
    void validatePurchaseAmount_NotDivisibleBy1000() {
        assertThatThrownBy(() -> LottoValidator.validatePurchaseAmount("1500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
    }

    @DisplayName("구입 금액이 0원이면 예외가 발생한다.")
    @Test
    void validatePurchaseAmount_Zero() {
        assertThatThrownBy(() -> LottoValidator.validatePurchaseAmount("0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 구입 금액은 0보다 커야 합니다.");
    }

    @DisplayName("정상적인 구입 금액은 예외가 발생하지 않는다.")
    @Test
    void validatePurchaseAmount_Valid() {
        assertThatNoException().isThrownBy(() -> LottoValidator.validatePurchaseAmount("2000"));
    }

    // --- 2. 당첨 번호 검증 테스트 ---

    @DisplayName("당첨 번호가 6개가 아니면 예외가 발생한다.")
    @Test
    void validateWinningNumbers_InvalidCount() {
        assertThatThrownBy(() -> LottoValidator.validateWinningNumbers("1,2,3,4,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 당첨 번호는 6개여야 합니다.");
    }

    @DisplayName("당첨 번호에 숫자가 아닌 값이 포함되면 예외가 발생한다.")
    @Test
    void validateWinningNumbers_ContainsNonNumeric() {
        assertThatThrownBy(() -> LottoValidator.validateWinningNumbers("1,2,3,4,5,a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 당첨 번호는 숫자만 입력해야 합니다.");
    }

    @DisplayName("당첨 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5,46", "0,1,2,3,4,5"})
    void validateWinningNumbers_OutOfRange(String input) {
        assertThatThrownBy(() -> LottoValidator.validateWinningNumbers(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("당첨 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void validateWinningNumbers_Duplicates() {
        assertThatThrownBy(() -> LottoValidator.validateWinningNumbers("1,2,3,4,5,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 당첨 번호에 중복된 숫자가 있습니다.");
    }

    @DisplayName("정상적인 당첨 번호는 예외가 발생하지 않는다.")
    @Test
    void validateWinningNumbers_Valid() {
        assertThatNoException().isThrownBy(() -> LottoValidator.validateWinningNumbers("1,2,3,4,5,6"));
    }

    // --- 3. 보너스 번호 검증 테스트 ---

    private final List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);

    @DisplayName("보너스 번호가 숫자가 아니면 예외가 발생한다.")
    @Test
    void validateBonusNumber_NotNumeric() {
        assertThatThrownBy(() -> LottoValidator.validateBonusNumber("a", winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 보너스 번호는 숫자여야 합니다.");
    }

    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @Test
    void validateBonusNumber_OutOfRange() {
        assertThatThrownBy(() -> LottoValidator.validateBonusNumber("46", winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void validateBonusNumber_DuplicateWithWinningNumbers() {
        assertThatThrownBy(() -> LottoValidator.validateBonusNumber("6", winningNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }

    @DisplayName("정상적인 보너스 번호는 예외가 발생하지 않는다.")
    @Test
    void validateBonusNumber_Valid() {
        assertThatNoException().isThrownBy(() -> LottoValidator.validateBonusNumber("7", winningNumbers));
    }
}