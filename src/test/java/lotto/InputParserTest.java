package lotto;

import lotto.util.InputParser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputParserTest {

    @Test
    @DisplayName("구입 금액 문자열을 정수로 변환한다")
    void 구입_금액_문자열을_정수로_변환한다() {
        int amount = InputParser.parseAmount("8000");
        
        assertThat(amount).isEqualTo(8000);
    }
    
    @DisplayName("구입 금액이 숫자가 아니면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(strings = {"abc", "8000원", "8,000", ""})
    void 구입_금액이_숫자가_아니면_예외가_발생한다(String invalidInput) {
        assertThatThrownBy(() -> InputParser.parseAmount(invalidInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
    
    @Test
    @DisplayName("당첨 번호 문자열을 리스트로 변환한다")
    void 당첨_번호_문자열을_리스트로_변환한다() {
        List<Integer> numbers = InputParser.parseWinningNumbers("1,2,3,4,5,6");
        
        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }
    
    @DisplayName("당첨 번호 형식이 잘못되면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5", "1,2,3,4,5,6,7", "1,2,3,4,5,a", "1,,3,4,5,6", ""})
    void 당첨_번호_형식이_잘못되면_예외가_발생한다(String invalidInput) {
        assertThatThrownBy(() -> InputParser.parseWinningNumbers(invalidInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
    
    @Test
    @DisplayName("보너스 번호 문자열을 정수로 변환한다")
    void 보너스_번호_문자열을_정수로_변환한다() {
        int bonusNumber = InputParser.parseBonusNumber("7");
        
        assertThat(bonusNumber).isEqualTo(7);
    }
    
    @DisplayName("보너스 번호가 숫자가 아니면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(strings = {"a", "7번", "", " "})
    void 보너스_번호가_숫자가_아니면_예외가_발생한다(String invalidInput) {
        assertThatThrownBy(() -> InputParser.parseBonusNumber(invalidInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}