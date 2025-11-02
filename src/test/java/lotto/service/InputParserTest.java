package lotto.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.exception.ErrorMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("InputParser 단위 테스트")
class InputParserTest {

    private InputParser inputParser;

    @BeforeEach
    void setUp() {
        inputParser = new InputParser();
    }

    // 1. parsePurchaseAmount 테스트
    @Test
    @DisplayName("유효한 구입 금액을 정수로 변환한다")
    void parsePurchaseAmount_Success() {
        // given
        String inputAmount = "14000";
        // when
        int amount = inputParser.parsePurchaseAmount(inputAmount);
        // then
        assertThat(amount).isEqualTo(14000);
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "1000j", "", " "})
    @DisplayName("구입 금액이 숫자가 아니면 예외를 발생시킨다")
    void parsePurchaseAmount_InvalidNumberFormat(String input) {
        // when & then
        assertThatThrownBy(() -> inputParser.parsePurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_NUMBER_FORMAT.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"1001", "1234", "500"})
    @DisplayName("구입 금액이 1000원 단위가 아니면 예외를 발생시킨다")
    void parsePurchaseAmount_InvalidUnit(String input) {
        // when & then
        assertThatThrownBy(() -> inputParser.parsePurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_PURCHASE_AMOUNT_UNIT.getMessage(1000));
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1000"})
    @DisplayName("구입 금액이 0원 이하이면 예외를 발생시킨다")
    void parsePurchaseAmount_NotPositive(String input) {
        // when & then
        assertThatThrownBy(() -> inputParser.parsePurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_PURCHASE_AMOUNT_MINIMUM.getMessage(0));
    }

    // 2. parseWinningNumbers 테스트
    @Test
    @DisplayName("쉼표로 구분된 당첨 번호를 정수 리스트로 변환한다")
    void parseWinningNumbers_Success() {
        // given
        String input = "1,2,3,4,5,6";
        // when
        List<Integer> numbers = inputParser.parseWinningNumbers(input);
        // then
        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @ParameterizedTest
    @ValueSource(strings = {"1,2,a,4,5,6", "1, ,3,4,5,6", "1,2,3,4,5,"})
    @DisplayName("당첨 번호에 숫자가 아닌 값이 포함되면 예외를 발생시킨다")
    void parseWinningNumbers_InvalidNumberFormat(String input) {
        // when & then
        assertThatThrownBy(() -> inputParser.parseWinningNumbers(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_NUMBER_FORMAT.getMessage());
    }

    // 3. parseBonusNumber 테스트
    @Test
    @DisplayName("보너스 번호를 정수로 변환한다")
    void parseBonusNumber_Success() {
        // given
        String input = "7";
        // when
        int bonusNumber = inputParser.parseBonusNumber(input);
        // then
        assertThat(bonusNumber).isEqualTo(7);
    }

    @ParameterizedTest
    @ValueSource(strings = {"a", "7b", "", " "})
    @DisplayName("보너스 번호가 숫자가 아니면 예외를 발생시킨다")
    void parseBonusNumber_InvalidNumberFormat(String input) {
        // when & then
        assertThatThrownBy(() -> inputParser.parseBonusNumber(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_NUMBER_FORMAT.getMessage());
    }
}
