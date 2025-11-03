package lotto.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class InputParserTest {
    @Nested
    @DisplayName("parsePurchaseAmount 메서드는")
    class ParsePurchaseAmount {

        @Test
        @DisplayName("정상적인 구입 금액을 int로 파싱한다.")
        void parsePurchaseAmount_Success() {
            String input = "8000";
            int amount = InputParser.parsePurchaseAmount(input);
            assertThat(amount).isEqualTo(8000);
        }

        @ParameterizedTest(name = "입력: {0}")
        @ValueSource(strings = {"abcd", "8000a", " 1000"})
        @DisplayName("구입 금액이 숫자가 아니면 예외를 발생시킨다.")
        void parsePurchaseAmount_NotANumber(String input) {
            assertThatThrownBy(() -> InputParser.parsePurchaseAmount(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 구입 금액은 숫자여야 합니다.");
        }

        @ParameterizedTest(name = "입력: {0}")
        @ValueSource(strings = {"900", "0", "-1000"})
        @DisplayName("구입 금액이 1000원 미만이면 예외를 발생시킨다.")
        void parsePurchaseAmount_LessThanMin(String input) {
            assertThatThrownBy(() -> InputParser.parsePurchaseAmount(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 구입 금액은 1,000원 이상이어야 합니다.");
        }

        @ParameterizedTest(name = "입력: {0}")
        @ValueSource(strings = {"1500", "2001"})
        @DisplayName("구입 금액이 1000원 단위가 아니면 예외를 발생시킨다.")
        void parsePurchaseAmount_InvalidUnit(String input) {
            assertThatThrownBy(() -> InputParser.parsePurchaseAmount(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 구입 금액은 1,000원으로 나누어 떨어져야 합니다.");
        }
    }

    @Nested
    @DisplayName("parseWinningNumbers 메서드는")
    class ParseWinningNumbers {

        @Test
        @DisplayName("정상적인 당첨 번호를 List<Integer>로 파싱한다 (공백 자동 제거).")
        void parseWinningNumbers_Success() {
            String input = "1, 2, 3, 4, 5, 6";
            List<Integer> numbers = InputParser.parseWinningNumbers(input);
            assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
        }

        @ParameterizedTest(name = "입력: {0}")
        @ValueSource(strings = {"1,2,3,4,5", "1,2,3,4,5,6,7", ""})
        @DisplayName("당첨 번호가 6개가 아니면 예외를 발생시킨다.")
        void parseWinningNumbers_InvalidCount(String input) {
            assertThatThrownBy(() -> InputParser.parseWinningNumbers(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 당첨 번호는 6개여야 합니다.");
        }

        @ParameterizedTest(name = "입력: {0}")
        @ValueSource(strings = {"1,2,3,4,5,a", "1, 2, 3, 4, 5, 6a"})
        @DisplayName("당첨 번호에 숫자가 아닌 값이 있으면 예외를 발생시킨다.")
        void parseWinningNumbers_NotANumber(String input) {
            assertThatThrownBy(() -> InputParser.parseWinningNumbers(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 당첨 번호는 숫자로만 입력해야 합니다.");
        }

        @ParameterizedTest(name = "입력: {0}")
        @ValueSource(strings = {"1,2,3,4,5,46", "0,1,2,3,4,5"})
        @DisplayName("당첨 번호가 1-45 범위를 벗어나면 예외를 발생시킨다.")
        void parseWinningNumbers_OutOfRange(String input) {
            assertThatThrownBy(() -> InputParser.parseWinningNumbers(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }

        @Test
        @DisplayName("당첨 번호에 중복된 숫자가 있으면 예외를 발생시킨다.")
        void parseWinningNumbers_Duplicates() {
            String input = "1,2,3,4,5,5";
            assertThatThrownBy(() -> InputParser.parseWinningNumbers(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 당첨 번호에 중복된 숫자가 있습니다.");
        }
    }

    @Nested
    @DisplayName("parseBonusNumber 메서드는")
    class ParseBonusNumber {

        private final List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);

        @Test
        @DisplayName("정상적인 보너스 번호를 int로 파싱한다.")
        void parseBonusNumber_Success() {
            String input = "7";
            int bonusNumber = InputParser.parseBonusNumber(input, winningNumbers);
            assertThat(bonusNumber).isEqualTo(7);
        }

        @Test
        @DisplayName("보너스 번호가 숫자가 아니면 예외를 발생시킨다.")
        void parseBonusNumber_NotANumber() {
            String input = "a";
            assertThatThrownBy(() -> InputParser.parseBonusNumber(input, winningNumbers))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 보너스 번호는 숫자여야 합니다.");
        }

        @ParameterizedTest(name = "입력: {0}")
        @ValueSource(strings = {"0", "46", "-1"})
        @DisplayName("보너스 번호가 1-45 범위를 벗어나면 예외를 발생시킨다.")
        void parseBonusNumber_OutOfRange(String input) {
            assertThatThrownBy(() -> InputParser.parseBonusNumber(input, winningNumbers))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }

        @ParameterizedTest(name = "입력: {0}")
        @ValueSource(strings = {"1", "3", "6"})
        @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외를 발생시킨다.")
        void parseBonusNumber_DuplicateWithWinningNumbers(String input) {
            assertThatThrownBy(() -> InputParser.parseBonusNumber(input, winningNumbers))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("[ERROR] 당첨 번호와 보너스 번호는 중복될 수 없습니다.");
        }
    }
}
