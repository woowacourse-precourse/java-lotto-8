package lotto.util;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoValidatorTest {
    @Test
    @DisplayName("입력값이 정상값일 때 테스트")
    void normalValueValidation() {
        int purchaseAmount = LottoValidator.parseNumber("8000");
        Assertions.assertDoesNotThrow(() -> LottoValidator.validateAmount(purchaseAmount));
    }

    @Test
    @DisplayName("로또 숫자들이 정상값일 때 테스트")
    void normalNumbersValidation() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        Assertions.assertDoesNotThrow(() -> LottoValidator.validateNumbers(numbers));
    }

    @Test
    @DisplayName("보너스 숫자가 범위에 포함되고, 중복이 아닐 때 테스트")
    void normalBonusNumbersValidation() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;
        Assertions.assertDoesNotThrow(() -> LottoValidator.validateBonusNumber(numbers, bonusNumber));
    }

    @Test
    @DisplayName("보너스 번호와 로또 번호가 겹치면 안된다.")
    void validateBonusNumber() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 4;
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> LottoValidator.validateBonusNumber(numbers, bonusNumber));
    }

    @Test
    @DisplayName("보너스 번호가 1 ~ 45가 아니면 안된다.")
    void validateBonusNumberRange() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 56;
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> LottoValidator.validateBonusNumber(numbers, bonusNumber));
    }

    @Test
    @DisplayName("당첨 번호 입력에 숫자가 아닌 입력이 들어오면 안된다.")
    void parseWinningNumbers() {
        String inputMessage = "1,2,3,a";
        Assertions.assertThrows(IllegalArgumentException.class, () -> LottoValidator.parseWinningNumbers(inputMessage));
    }

    @Test
    @DisplayName("입력값이 숫자가 아니면 안된다.")
    void parseNumberTest() {
        String input = "erwq";
        Assertions.assertThrows(IllegalArgumentException.class, () -> LottoValidator.parseNumber(input));
    }

    @Test
    @DisplayName("입력값이 1000원보다 작으면 안된다.")
    void amountMin() {
        int purchaseAmount = 900;
        Assertions.assertThrows(IllegalArgumentException.class, () -> LottoValidator.validateAmount(purchaseAmount));
    }

    @Test
    @DisplayName("입력값이 100_000 원보다 크면 안된다.")
    void amountMax() {
        int purchaseAmount = 100_001;
        Assertions.assertThrows(IllegalArgumentException.class, () -> LottoValidator.validateAmount(purchaseAmount));
    }

    @Test
    @DisplayName("입력값 % 1000 != 0 이면 안된다.")
    void amountUnit() {
        int purchaseAmount = 5001;
        Assertions.assertThrows(IllegalArgumentException.class, () -> LottoValidator.validateAmount(purchaseAmount));
    }

    @Test
    @DisplayName("로또의 숫자는 1 ~ 45 이여야 한다.")
    void numberRange() {
        List<Integer> numbers = List.of(1, 4, 6, 56, 0, 1);
        Assertions.assertThrows(IllegalArgumentException.class, () -> LottoValidator.validateNumbers(numbers));
    }

    @Test
    @DisplayName("로또는 6개의 숫자로 이루어져야 한다.")
    void numberCount() {
        List<Integer> numbers = List.of(1, 4, 6, 7, 45);
        Assertions.assertThrows(IllegalArgumentException.class, () -> LottoValidator.validateNumbers(numbers));
    }

    @Test
    @DisplayName("로또의 숫자는 중복되면 안된다.")
    void duplicateNumbers() {
        List<Integer> numbers = List.of(1, 4, 6, 7, 45, 45);
        Assertions.assertThrows(IllegalArgumentException.class, () -> LottoValidator.validateNumbers(numbers));
    }
}