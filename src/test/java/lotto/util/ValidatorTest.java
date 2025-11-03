package lotto.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class ValidatorTest {

    @Nested
    @DisplayName("구입 금액 검증")
    class PurchaseAmountValidation {

        @Test
        @DisplayName("1000원 단위로 나누어 떨어지는 경우 통과된다")
        void validPurchaseAmount() {
            String input = "5000";

            assertThatCode(() -> Validator.validatePurchaseAmount(input))
                    .doesNotThrowAnyException();
        }

        @Test
        @DisplayName("1000원 단위가 아닌 경우 예외 발생")
        void invalidPurchaseAmount() {
            String input = "5500";

            assertThatThrownBy(() -> Validator.validatePurchaseAmount(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        }

        @Test
        @DisplayName("숫자가 아닌 입력값이면 예외 발생")
        void nonNumericInput() {
            String input = "5000원";

            assertThatThrownBy(() -> Validator.validatePurchaseAmount(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        }
    }

    @Nested
    @DisplayName("당첨 번호 검증")
    class WinningNumbersValidation {

        @Test
        @DisplayName("6개, 중복 없음, 1~45 범위면 통과된다")
        void validWinningNumbers() {
            List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

            assertThatCode(() -> Validator.validateWinningNumbers(numbers))
                    .doesNotThrowAnyException();
        }

        @Test
        @DisplayName("6개 미만이면 예외 발생")
        void lessThanSixNumbers() {
            List<Integer> numbers = List.of(1, 2, 3, 4, 5);

            assertThatThrownBy(() -> Validator.validateWinningNumbers(numbers))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        }

        @Test
        @DisplayName("중복된 번호가 있으면 예외 발생")
        void duplicateNumbers() {
            List<Integer> numbers = List.of(1, 2, 2, 3, 4, 5);

            assertThatThrownBy(() -> Validator.validateWinningNumbers(numbers))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        }

        @Test
        @DisplayName("1~45 범위를 벗어나면 예외 발생")
        void numberOutOfRange() {
            List<Integer> numbers = List.of(0, 2, 3, 4, 5, 6);

            assertThatThrownBy(() -> Validator.validateWinningNumbers(numbers))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        }
    }

    @Nested
    @DisplayName("보너스 번호 검증")
    class BonusNumberValidation {

        @Test
        @DisplayName("1~45 범위이며 당첨 번호와 중복되지 않으면 통과된다")
        void validBonusNumber() {
            List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
            String bonus = "7";

            assertThatCode(() -> Validator.validateBonusNumber(bonus, winning))
                    .doesNotThrowAnyException();
        }

        @Test
        @DisplayName("보너스 번호가 숫자가 아니면 예외 발생")
        void nonNumericBonus() {
            List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
            String bonus = "a";

            assertThatThrownBy(() -> Validator.validateBonusNumber(bonus, winning))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        }

        @Test
        @DisplayName("보너스 번호가 1 미만이면 예외 발생")
        void bonusBelowOne() {
            List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
            String bonus = "0";

            assertThatThrownBy(() -> Validator.validateBonusNumber(bonus, winning))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        }

        @Test
        @DisplayName("보너스 번호가 45 초과이면 예외 발생")
        void bonusAboveFortyFive() {
            List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
            String bonus = "46";

            assertThatThrownBy(() -> Validator.validateBonusNumber(bonus, winning))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        }

        @Test
        @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외 발생")
        void bonusDuplicateWithWinningNumbers() {
            List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
            String bonus = "6";

            assertThatThrownBy(() -> Validator.validateBonusNumber(bonus, winning))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        }
    }
}
